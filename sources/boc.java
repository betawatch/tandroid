// default package

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class boc extends cs2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public znc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public boc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        znc zncVar = new znc();
        zncVar.c = null;
        zncVar.d = w;
        zncVar.b = new ync();
        this.c = zncVar;
    }

    public static boc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            boc bocVar = new boc();
            ThreadLocal threadLocal = tm9.a;
            bocVar.b = resources.getDrawable(i, theme);
            new aoc(((Drawable) bocVar.b).getConstantState());
            return bocVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    boc bocVar2 = new boc();
                    bocVar2.inflate(resources, xml, asAttributeSet, theme);
                    return bocVar2;
                }
            } while (next != 1);
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    public final PorterDuffColorFilter d(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.s;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.e;
        if (colorFilter == null) {
            colorFilter = this.d;
        }
        Matrix matrix = this.r;
        canvas.getMatrix(matrix);
        float[] fArr = this.n;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(2048, width);
        int min2 = Math.min(2048, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        znc zncVar = this.c;
        Bitmap bitmap = zncVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != zncVar.f.getHeight()) {
            zncVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            zncVar.k = true;
        }
        boolean z = this.h;
        znc zncVar2 = this.c;
        if (!z) {
            zncVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(zncVar2.f);
            ync yncVar = zncVar2.b;
            yncVar.a(yncVar.g, ync.p, canvas2, min, min2);
        } else if (zncVar2.k || zncVar2.g != zncVar2.c || zncVar2.h != zncVar2.d || zncVar2.j != zncVar2.e || zncVar2.i != zncVar2.b.getRootAlpha()) {
            znc zncVar3 = this.c;
            zncVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(zncVar3.f);
            ync yncVar2 = zncVar3.b;
            yncVar2.a(yncVar2.g, ync.p, canvas3, min, min2);
            znc zncVar4 = this.c;
            zncVar4.g = zncVar4.c;
            zncVar4.h = zncVar4.d;
            zncVar4.i = zncVar4.b.getRootAlpha();
            zncVar4.j = zncVar4.e;
            zncVar4.k = false;
        }
        znc zncVar5 = this.c;
        if (zncVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (zncVar5.l == null) {
                Paint paint2 = new Paint();
                zncVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            zncVar5.l.setAlpha(zncVar5.b.getRootAlpha());
            zncVar5.l.setColorFilter(colorFilter);
            paint = zncVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(zncVar5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getAlpha() : this.c.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getColorFilter() : this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (((Drawable) this.b) != null && Build.VERSION.SDK_INT >= 24) {
            return new aoc(((Drawable) this.b).getConstantState());
        }
        this.c.a = getChangingConfigurations();
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.c.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.c.b.h;
    }

    @Override // cs2, android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        int i2;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        znc zncVar = this.c;
        zncVar.b = new ync();
        TypedArray d = fdf.d(resources, theme, attributeSet, af0.b);
        znc zncVar2 = this.c;
        ync yncVar = zncVar2.b;
        int i3 = !fdf.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        zncVar2.d = mode;
        ColorStateList colorStateList = null;
        int i4 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            d.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i5 < 28 || i5 > 31) {
                Resources resources2 = d.getResources();
                int resourceId = d.getResourceId(1, 0);
                ThreadLocal threadLocal = gp2.a;
                try {
                    colorStateList = gp2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            zncVar2.c = colorStateList2;
        }
        boolean z = zncVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        zncVar2.e = z;
        float f = yncVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        yncVar.j = f;
        float f2 = yncVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        yncVar.k = f2;
        if (yncVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        yncVar.h = d.getDimension(3, yncVar.h);
        float dimension = d.getDimension(2, yncVar.i);
        yncVar.i = dimension;
        if (yncVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = yncVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        yncVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            yncVar.m = string;
            yncVar.o.put(string, yncVar);
        }
        d.recycle();
        zncVar.a = getChangingConfigurations();
        zncVar.k = true;
        znc zncVar3 = this.c;
        ync yncVar2 = zncVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        vnc vncVar = yncVar2.g;
        pt ptVar = yncVar2.o;
        arrayDeque.push(vncVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                vnc vncVar2 = (vnc) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    unc uncVar = new unc();
                    uncVar.e = 0.0f;
                    uncVar.g = 1.0f;
                    uncVar.h = 1.0f;
                    uncVar.i = 0.0f;
                    uncVar.j = 1.0f;
                    uncVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    uncVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    uncVar.m = join;
                    uncVar.n = 4.0f;
                    TypedArray d2 = fdf.d(resources, theme, attributeSet, af0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            uncVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            uncVar.a = x6f.c(string3);
                        }
                        uncVar.f = fdf.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = uncVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        uncVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        uncVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? uncVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        uncVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? uncVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = uncVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        uncVar.n = f4;
                        uncVar.d = fdf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = uncVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        uncVar.g = f5;
                        float f6 = uncVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        uncVar.e = f6;
                        float f7 = uncVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        uncVar.j = f7;
                        float f8 = uncVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        uncVar.k = f8;
                        float f9 = uncVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        uncVar.i = f9;
                        int i8 = uncVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        uncVar.c = i8;
                    }
                    d2.recycle();
                    vncVar2.b.add(uncVar);
                    if (uncVar.getPathName() != null) {
                        ptVar.put(uncVar.getPathName(), uncVar);
                    }
                    zncVar3.a = zncVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    tnc tncVar = new tnc();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = fdf.d(resources, theme, attributeSet, af0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            tncVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            tncVar.a = x6f.c(string5);
                        }
                        tncVar.c = !fdf.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    vncVar2.b.add(tncVar);
                    if (tncVar.getPathName() != null) {
                        ptVar.put(tncVar.getPathName(), tncVar);
                    }
                    zncVar3.a = zncVar3.a;
                } else if ("group".equals(name)) {
                    vnc vncVar3 = new vnc();
                    TypedArray d4 = fdf.d(resources, theme, attributeSet, af0.c);
                    float f10 = vncVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    vncVar3.c = f10;
                    vncVar3.d = d4.getFloat(1, vncVar3.d);
                    vncVar3.e = d4.getFloat(2, vncVar3.e);
                    float f11 = vncVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    vncVar3.f = f11;
                    float f12 = vncVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    vncVar3.g = f12;
                    float f13 = vncVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    vncVar3.h = f13;
                    float f14 = vncVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    vncVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        vncVar3.k = string6;
                    }
                    vncVar3.c();
                    d4.recycle();
                    vncVar2.b.add(vncVar3);
                    arrayDeque.push(vncVar3);
                    if (vncVar3.getGroupName() != null) {
                        ptVar.put(vncVar3.getGroupName(), vncVar3);
                    }
                    zncVar3.a = zncVar3.a;
                }
                i2 = 1;
            } else {
                i = depth;
                i2 = 1;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i4 = i2;
            depth = i;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.d = d(zncVar.c, zncVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.isAutoMirrored() : this.c.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        znc zncVar = this.c;
        if (zncVar == null) {
            return false;
        }
        ync yncVar = zncVar.b;
        Boolean bool = yncVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(yncVar.g.a());
            yncVar.n = bool;
        }
        if (bool.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.c.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f && super.mutate() == this) {
            znc zncVar = this.c;
            znc zncVar2 = new znc();
            zncVar2.c = null;
            zncVar2.d = w;
            if (zncVar != null) {
                zncVar2.a = zncVar.a;
                ync yncVar = new ync(zncVar.b);
                zncVar2.b = yncVar;
                if (zncVar.b.e != null) {
                    yncVar.e = new Paint(zncVar.b.e);
                }
                if (zncVar.b.d != null) {
                    zncVar2.b.d = new Paint(zncVar.b.d);
                }
                zncVar2.c = zncVar.c;
                zncVar2.d = zncVar.d;
                zncVar2.e = zncVar.e;
            }
            this.c = zncVar2;
            this.f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        znc zncVar = this.c;
        ColorStateList colorStateList = zncVar.c;
        if (colorStateList == null || (mode = zncVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        ync yncVar = zncVar.b;
        Boolean bool = yncVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(yncVar.g.a());
            yncVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = zncVar.b.g.b(iArr);
            zncVar.k |= b;
            if (b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // cs2, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.c.b.getRootAlpha() != i) {
            this.c.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.c.e = z;
        }
    }

    @Override // cs2, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        znc zncVar = this.c;
        if (zncVar.c != colorStateList) {
            zncVar.c = colorStateList;
            this.d = d(colorStateList, zncVar.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        znc zncVar = this.c;
        if (zncVar.d != mode) {
            zncVar.d = mode;
            this.d = d(zncVar.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public boc(znc zncVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = zncVar;
        this.d = d(zncVar.c, zncVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
