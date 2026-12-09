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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class imc extends rr2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public gmc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public imc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        gmc gmcVar = new gmc();
        gmcVar.c = null;
        gmcVar.d = w;
        gmcVar.b = new fmc();
        this.c = gmcVar;
    }

    public static imc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            imc imcVar = new imc();
            ThreadLocal threadLocal = ul9.a;
            imcVar.b = resources.getDrawable(i, theme);
            new hmc(((Drawable) imcVar.b).getConstantState());
            return imcVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    imc imcVar2 = new imc();
                    imcVar2.inflate(resources, xml, asAttributeSet, theme);
                    return imcVar2;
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
        gmc gmcVar = this.c;
        Bitmap bitmap = gmcVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != gmcVar.f.getHeight()) {
            gmcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            gmcVar.k = true;
        }
        boolean z = this.h;
        gmc gmcVar2 = this.c;
        if (!z) {
            gmcVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(gmcVar2.f);
            fmc fmcVar = gmcVar2.b;
            fmcVar.a(fmcVar.g, fmc.p, canvas2, min, min2);
        } else if (gmcVar2.k || gmcVar2.g != gmcVar2.c || gmcVar2.h != gmcVar2.d || gmcVar2.j != gmcVar2.e || gmcVar2.i != gmcVar2.b.getRootAlpha()) {
            gmc gmcVar3 = this.c;
            gmcVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(gmcVar3.f);
            fmc fmcVar2 = gmcVar3.b;
            fmcVar2.a(fmcVar2.g, fmc.p, canvas3, min, min2);
            gmc gmcVar4 = this.c;
            gmcVar4.g = gmcVar4.c;
            gmcVar4.h = gmcVar4.d;
            gmcVar4.i = gmcVar4.b.getRootAlpha();
            gmcVar4.j = gmcVar4.e;
            gmcVar4.k = false;
        }
        gmc gmcVar5 = this.c;
        if (gmcVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (gmcVar5.l == null) {
                Paint paint2 = new Paint();
                gmcVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            gmcVar5.l.setAlpha(gmcVar5.b.getRootAlpha());
            gmcVar5.l.setColorFilter(colorFilter);
            paint = gmcVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(gmcVar5.f, (Rect) null, rect, paint);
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
            return new hmc(((Drawable) this.b).getConstantState());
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

    @Override // rr2, android.graphics.drawable.Drawable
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
        gmc gmcVar = this.c;
        gmcVar.b = new fmc();
        TypedArray d = ibf.d(resources, theme, attributeSet, ze0.b);
        gmc gmcVar2 = this.c;
        fmc fmcVar = gmcVar2.b;
        int i3 = !ibf.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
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
        gmcVar2.d = mode;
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
                ThreadLocal threadLocal = uo2.a;
                try {
                    colorStateList = uo2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            gmcVar2.c = colorStateList2;
        }
        boolean z = gmcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        gmcVar2.e = z;
        float f = fmcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        fmcVar.j = f;
        float f2 = fmcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        fmcVar.k = f2;
        if (fmcVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        fmcVar.h = d.getDimension(3, fmcVar.h);
        float dimension = d.getDimension(2, fmcVar.i);
        fmcVar.i = dimension;
        if (fmcVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = fmcVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        fmcVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            fmcVar.m = string;
            fmcVar.o.put(string, fmcVar);
        }
        d.recycle();
        gmcVar.a = getChangingConfigurations();
        gmcVar.k = true;
        gmc gmcVar3 = this.c;
        fmc fmcVar2 = gmcVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        cmc cmcVar = fmcVar2.g;
        ot otVar = fmcVar2.o;
        arrayDeque.push(cmcVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                cmc cmcVar2 = (cmc) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    bmc bmcVar = new bmc();
                    bmcVar.e = 0.0f;
                    bmcVar.g = 1.0f;
                    bmcVar.h = 1.0f;
                    bmcVar.i = 0.0f;
                    bmcVar.j = 1.0f;
                    bmcVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    bmcVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    bmcVar.m = join;
                    bmcVar.n = 4.0f;
                    TypedArray d2 = ibf.d(resources, theme, attributeSet, ze0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            bmcVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            bmcVar.a = x4f.c(string3);
                        }
                        bmcVar.f = ibf.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = bmcVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        bmcVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        bmcVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? bmcVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        bmcVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? bmcVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = bmcVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        bmcVar.n = f4;
                        bmcVar.d = ibf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = bmcVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        bmcVar.g = f5;
                        float f6 = bmcVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        bmcVar.e = f6;
                        float f7 = bmcVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        bmcVar.j = f7;
                        float f8 = bmcVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        bmcVar.k = f8;
                        float f9 = bmcVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        bmcVar.i = f9;
                        int i8 = bmcVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        bmcVar.c = i8;
                    }
                    d2.recycle();
                    cmcVar2.b.add(bmcVar);
                    if (bmcVar.getPathName() != null) {
                        otVar.put(bmcVar.getPathName(), bmcVar);
                    }
                    gmcVar3.a = gmcVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    amc amcVar = new amc();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = ibf.d(resources, theme, attributeSet, ze0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            amcVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            amcVar.a = x4f.c(string5);
                        }
                        amcVar.c = !ibf.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    cmcVar2.b.add(amcVar);
                    if (amcVar.getPathName() != null) {
                        otVar.put(amcVar.getPathName(), amcVar);
                    }
                    gmcVar3.a = gmcVar3.a;
                } else if ("group".equals(name)) {
                    cmc cmcVar3 = new cmc();
                    TypedArray d4 = ibf.d(resources, theme, attributeSet, ze0.c);
                    float f10 = cmcVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    cmcVar3.c = f10;
                    cmcVar3.d = d4.getFloat(1, cmcVar3.d);
                    cmcVar3.e = d4.getFloat(2, cmcVar3.e);
                    float f11 = cmcVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    cmcVar3.f = f11;
                    float f12 = cmcVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    cmcVar3.g = f12;
                    float f13 = cmcVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    cmcVar3.h = f13;
                    float f14 = cmcVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    cmcVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        cmcVar3.k = string6;
                    }
                    cmcVar3.c();
                    d4.recycle();
                    cmcVar2.b.add(cmcVar3);
                    arrayDeque.push(cmcVar3);
                    if (cmcVar3.getGroupName() != null) {
                        otVar.put(cmcVar3.getGroupName(), cmcVar3);
                    }
                    gmcVar3.a = gmcVar3.a;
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
        this.d = d(gmcVar.c, gmcVar.d);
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
        gmc gmcVar = this.c;
        if (gmcVar == null) {
            return false;
        }
        fmc fmcVar = gmcVar.b;
        Boolean bool = fmcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(fmcVar.g.a());
            fmcVar.n = bool;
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
            gmc gmcVar = this.c;
            gmc gmcVar2 = new gmc();
            gmcVar2.c = null;
            gmcVar2.d = w;
            if (gmcVar != null) {
                gmcVar2.a = gmcVar.a;
                fmc fmcVar = new fmc(gmcVar.b);
                gmcVar2.b = fmcVar;
                if (gmcVar.b.e != null) {
                    fmcVar.e = new Paint(gmcVar.b.e);
                }
                if (gmcVar.b.d != null) {
                    gmcVar2.b.d = new Paint(gmcVar.b.d);
                }
                gmcVar2.c = gmcVar.c;
                gmcVar2.d = gmcVar.d;
                gmcVar2.e = gmcVar.e;
            }
            this.c = gmcVar2;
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
        gmc gmcVar = this.c;
        ColorStateList colorStateList = gmcVar.c;
        if (colorStateList == null || (mode = gmcVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        fmc fmcVar = gmcVar.b;
        Boolean bool = fmcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(fmcVar.g.a());
            fmcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = gmcVar.b.g.b(iArr);
            gmcVar.k |= b;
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

    @Override // rr2, android.graphics.drawable.Drawable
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

    @Override // rr2, android.graphics.drawable.Drawable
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
        gmc gmcVar = this.c;
        if (gmcVar.c != colorStateList) {
            gmcVar.c = colorStateList;
            this.d = d(colorStateList, gmcVar.d);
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
        gmc gmcVar = this.c;
        if (gmcVar.d != mode) {
            gmcVar.d = mode;
            this.d = d(gmcVar.c, mode);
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

    public imc(gmc gmcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = gmcVar;
        this.d = d(gmcVar.c, gmcVar.d);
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
