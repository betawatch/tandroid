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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class eyc extends iu2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public cyc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public eyc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        cyc cycVar = new cyc();
        cycVar.c = null;
        cycVar.d = w;
        cycVar.b = new byc();
        this.c = cycVar;
    }

    public static eyc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            eyc eycVar = new eyc();
            ThreadLocal threadLocal = ku9.a;
            eycVar.b = resources.getDrawable(i, theme);
            new dyc(((Drawable) eycVar.b).getConstantState());
            return eycVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    eyc eycVar2 = new eyc();
                    eycVar2.inflate(resources, xml, asAttributeSet, theme);
                    return eycVar2;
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
        cyc cycVar = this.c;
        Bitmap bitmap = cycVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != cycVar.f.getHeight()) {
            cycVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            cycVar.k = true;
        }
        boolean z = this.h;
        cyc cycVar2 = this.c;
        if (!z) {
            cycVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(cycVar2.f);
            byc bycVar = cycVar2.b;
            bycVar.a(bycVar.g, byc.p, canvas2, min, min2);
        } else if (cycVar2.k || cycVar2.g != cycVar2.c || cycVar2.h != cycVar2.d || cycVar2.j != cycVar2.e || cycVar2.i != cycVar2.b.getRootAlpha()) {
            cyc cycVar3 = this.c;
            cycVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(cycVar3.f);
            byc bycVar2 = cycVar3.b;
            bycVar2.a(bycVar2.g, byc.p, canvas3, min, min2);
            cyc cycVar4 = this.c;
            cycVar4.g = cycVar4.c;
            cycVar4.h = cycVar4.d;
            cycVar4.i = cycVar4.b.getRootAlpha();
            cycVar4.j = cycVar4.e;
            cycVar4.k = false;
        }
        cyc cycVar5 = this.c;
        if (cycVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (cycVar5.l == null) {
                Paint paint2 = new Paint();
                cycVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            cycVar5.l.setAlpha(cycVar5.b.getRootAlpha());
            cycVar5.l.setColorFilter(colorFilter);
            paint = cycVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(cycVar5.f, (Rect) null, rect, paint);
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
            return new dyc(((Drawable) this.b).getConstantState());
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

    @Override // iu2, android.graphics.drawable.Drawable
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
        cyc cycVar = this.c;
        cycVar.b = new byc();
        TypedArray d = ipf.d(resources, theme, attributeSet, lg0.b);
        cyc cycVar2 = this.c;
        byc bycVar = cycVar2.b;
        int i3 = !ipf.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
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
        cycVar2.d = mode;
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
                ThreadLocal threadLocal = lr2.a;
                try {
                    colorStateList = lr2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            cycVar2.c = colorStateList2;
        }
        boolean z = cycVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        cycVar2.e = z;
        float f = bycVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        bycVar.j = f;
        float f2 = bycVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        bycVar.k = f2;
        if (bycVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        bycVar.h = d.getDimension(3, bycVar.h);
        float dimension = d.getDimension(2, bycVar.i);
        bycVar.i = dimension;
        if (bycVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = bycVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        bycVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            bycVar.m = string;
            bycVar.o.put(string, bycVar);
        }
        d.recycle();
        cycVar.a = getChangingConfigurations();
        cycVar.k = true;
        cyc cycVar3 = this.c;
        byc bycVar2 = cycVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        yxc yxcVar = bycVar2.g;
        ru ruVar = bycVar2.o;
        arrayDeque.push(yxcVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                yxc yxcVar2 = (yxc) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    xxc xxcVar = new xxc();
                    xxcVar.e = 0.0f;
                    xxcVar.g = 1.0f;
                    xxcVar.h = 1.0f;
                    xxcVar.i = 0.0f;
                    xxcVar.j = 1.0f;
                    xxcVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    xxcVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    xxcVar.m = join;
                    xxcVar.n = 4.0f;
                    TypedArray d2 = ipf.d(resources, theme, attributeSet, lg0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            xxcVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            xxcVar.a = xif.c(string3);
                        }
                        xxcVar.f = ipf.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = xxcVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        xxcVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        xxcVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? xxcVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        xxcVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? xxcVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = xxcVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        xxcVar.n = f4;
                        xxcVar.d = ipf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = xxcVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        xxcVar.g = f5;
                        float f6 = xxcVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        xxcVar.e = f6;
                        float f7 = xxcVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        xxcVar.j = f7;
                        float f8 = xxcVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        xxcVar.k = f8;
                        float f9 = xxcVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        xxcVar.i = f9;
                        int i8 = xxcVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        xxcVar.c = i8;
                    }
                    d2.recycle();
                    yxcVar2.b.add(xxcVar);
                    if (xxcVar.getPathName() != null) {
                        ruVar.put(xxcVar.getPathName(), xxcVar);
                    }
                    cycVar3.a = cycVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    wxc wxcVar = new wxc();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = ipf.d(resources, theme, attributeSet, lg0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            wxcVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            wxcVar.a = xif.c(string5);
                        }
                        wxcVar.c = !ipf.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    yxcVar2.b.add(wxcVar);
                    if (wxcVar.getPathName() != null) {
                        ruVar.put(wxcVar.getPathName(), wxcVar);
                    }
                    cycVar3.a = cycVar3.a;
                } else if ("group".equals(name)) {
                    yxc yxcVar3 = new yxc();
                    TypedArray d4 = ipf.d(resources, theme, attributeSet, lg0.c);
                    float f10 = yxcVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    yxcVar3.c = f10;
                    yxcVar3.d = d4.getFloat(1, yxcVar3.d);
                    yxcVar3.e = d4.getFloat(2, yxcVar3.e);
                    float f11 = yxcVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    yxcVar3.f = f11;
                    float f12 = yxcVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    yxcVar3.g = f12;
                    float f13 = yxcVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    yxcVar3.h = f13;
                    float f14 = yxcVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    yxcVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        yxcVar3.k = string6;
                    }
                    yxcVar3.c();
                    d4.recycle();
                    yxcVar2.b.add(yxcVar3);
                    arrayDeque.push(yxcVar3);
                    if (yxcVar3.getGroupName() != null) {
                        ruVar.put(yxcVar3.getGroupName(), yxcVar3);
                    }
                    cycVar3.a = cycVar3.a;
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
        this.d = d(cycVar.c, cycVar.d);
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
        cyc cycVar = this.c;
        if (cycVar == null) {
            return false;
        }
        byc bycVar = cycVar.b;
        Boolean bool = bycVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(bycVar.g.a());
            bycVar.n = bool;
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
            cyc cycVar = this.c;
            cyc cycVar2 = new cyc();
            cycVar2.c = null;
            cycVar2.d = w;
            if (cycVar != null) {
                cycVar2.a = cycVar.a;
                byc bycVar = new byc(cycVar.b);
                cycVar2.b = bycVar;
                if (cycVar.b.e != null) {
                    bycVar.e = new Paint(cycVar.b.e);
                }
                if (cycVar.b.d != null) {
                    cycVar2.b.d = new Paint(cycVar.b.d);
                }
                cycVar2.c = cycVar.c;
                cycVar2.d = cycVar.d;
                cycVar2.e = cycVar.e;
            }
            this.c = cycVar2;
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
        cyc cycVar = this.c;
        ColorStateList colorStateList = cycVar.c;
        if (colorStateList == null || (mode = cycVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        byc bycVar = cycVar.b;
        Boolean bool = bycVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(bycVar.g.a());
            bycVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = cycVar.b.g.b(iArr);
            cycVar.k |= b;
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

    @Override // iu2, android.graphics.drawable.Drawable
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

    @Override // iu2, android.graphics.drawable.Drawable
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
        cyc cycVar = this.c;
        if (cycVar.c != colorStateList) {
            cycVar.c = colorStateList;
            this.d = d(colorStateList, cycVar.d);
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
        cyc cycVar = this.c;
        if (cycVar.d != mode) {
            cycVar.d = mode;
            this.d = d(cycVar.c, mode);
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

    public eyc(cyc cycVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = cycVar;
        this.d = d(cycVar.c, cycVar.d);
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
