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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class erc extends as2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public crc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public erc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        crc crcVar = new crc();
        crcVar.c = null;
        crcVar.d = w;
        crcVar.b = new brc();
        this.c = crcVar;
    }

    public static erc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            erc ercVar = new erc();
            ThreadLocal threadLocal = so9.a;
            ercVar.b = resources.getDrawable(i, theme);
            new drc(((Drawable) ercVar.b).getConstantState());
            return ercVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    erc ercVar2 = new erc();
                    ercVar2.inflate(resources, xml, asAttributeSet, theme);
                    return ercVar2;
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
        crc crcVar = this.c;
        Bitmap bitmap = crcVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != crcVar.f.getHeight()) {
            crcVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            crcVar.k = true;
        }
        boolean z = this.h;
        crc crcVar2 = this.c;
        if (!z) {
            crcVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(crcVar2.f);
            brc brcVar = crcVar2.b;
            brcVar.a(brcVar.g, brc.p, canvas2, min, min2);
        } else if (crcVar2.k || crcVar2.g != crcVar2.c || crcVar2.h != crcVar2.d || crcVar2.j != crcVar2.e || crcVar2.i != crcVar2.b.getRootAlpha()) {
            crc crcVar3 = this.c;
            crcVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(crcVar3.f);
            brc brcVar2 = crcVar3.b;
            brcVar2.a(brcVar2.g, brc.p, canvas3, min, min2);
            crc crcVar4 = this.c;
            crcVar4.g = crcVar4.c;
            crcVar4.h = crcVar4.d;
            crcVar4.i = crcVar4.b.getRootAlpha();
            crcVar4.j = crcVar4.e;
            crcVar4.k = false;
        }
        crc crcVar5 = this.c;
        if (crcVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (crcVar5.l == null) {
                Paint paint2 = new Paint();
                crcVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            crcVar5.l.setAlpha(crcVar5.b.getRootAlpha());
            crcVar5.l.setColorFilter(colorFilter);
            paint = crcVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(crcVar5.f, (Rect) null, rect, paint);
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
            return new drc(((Drawable) this.b).getConstantState());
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

    @Override // as2, android.graphics.drawable.Drawable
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
        crc crcVar = this.c;
        crcVar.b = new brc();
        TypedArray d = mgf.d(resources, theme, attributeSet, af0.b);
        crc crcVar2 = this.c;
        brc brcVar = crcVar2.b;
        int i3 = !mgf.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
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
        crcVar2.d = mode;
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
                ThreadLocal threadLocal = ep2.a;
                try {
                    colorStateList = ep2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            crcVar2.c = colorStateList2;
        }
        boolean z = crcVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        crcVar2.e = z;
        float f = brcVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        brcVar.j = f;
        float f2 = brcVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        brcVar.k = f2;
        if (brcVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        brcVar.h = d.getDimension(3, brcVar.h);
        float dimension = d.getDimension(2, brcVar.i);
        brcVar.i = dimension;
        if (brcVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = brcVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        brcVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            brcVar.m = string;
            brcVar.o.put(string, brcVar);
        }
        d.recycle();
        crcVar.a = getChangingConfigurations();
        crcVar.k = true;
        crc crcVar3 = this.c;
        brc brcVar2 = crcVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        yqc yqcVar = brcVar2.g;
        pt ptVar = brcVar2.o;
        arrayDeque.push(yqcVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                yqc yqcVar2 = (yqc) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    xqc xqcVar = new xqc();
                    xqcVar.e = 0.0f;
                    xqcVar.g = 1.0f;
                    xqcVar.h = 1.0f;
                    xqcVar.i = 0.0f;
                    xqcVar.j = 1.0f;
                    xqcVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    xqcVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    xqcVar.m = join;
                    xqcVar.n = 4.0f;
                    TypedArray d2 = mgf.d(resources, theme, attributeSet, af0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            xqcVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            xqcVar.a = daf.c(string3);
                        }
                        xqcVar.f = mgf.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = xqcVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        xqcVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        xqcVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? xqcVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        xqcVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? xqcVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = xqcVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        xqcVar.n = f4;
                        xqcVar.d = mgf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = xqcVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        xqcVar.g = f5;
                        float f6 = xqcVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        xqcVar.e = f6;
                        float f7 = xqcVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        xqcVar.j = f7;
                        float f8 = xqcVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        xqcVar.k = f8;
                        float f9 = xqcVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        xqcVar.i = f9;
                        int i8 = xqcVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        xqcVar.c = i8;
                    }
                    d2.recycle();
                    yqcVar2.b.add(xqcVar);
                    if (xqcVar.getPathName() != null) {
                        ptVar.put(xqcVar.getPathName(), xqcVar);
                    }
                    crcVar3.a = crcVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    wqc wqcVar = new wqc();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = mgf.d(resources, theme, attributeSet, af0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            wqcVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            wqcVar.a = daf.c(string5);
                        }
                        wqcVar.c = !mgf.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    yqcVar2.b.add(wqcVar);
                    if (wqcVar.getPathName() != null) {
                        ptVar.put(wqcVar.getPathName(), wqcVar);
                    }
                    crcVar3.a = crcVar3.a;
                } else if ("group".equals(name)) {
                    yqc yqcVar3 = new yqc();
                    TypedArray d4 = mgf.d(resources, theme, attributeSet, af0.c);
                    float f10 = yqcVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    yqcVar3.c = f10;
                    yqcVar3.d = d4.getFloat(1, yqcVar3.d);
                    yqcVar3.e = d4.getFloat(2, yqcVar3.e);
                    float f11 = yqcVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    yqcVar3.f = f11;
                    float f12 = yqcVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    yqcVar3.g = f12;
                    float f13 = yqcVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    yqcVar3.h = f13;
                    float f14 = yqcVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    yqcVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        yqcVar3.k = string6;
                    }
                    yqcVar3.c();
                    d4.recycle();
                    yqcVar2.b.add(yqcVar3);
                    arrayDeque.push(yqcVar3);
                    if (yqcVar3.getGroupName() != null) {
                        ptVar.put(yqcVar3.getGroupName(), yqcVar3);
                    }
                    crcVar3.a = crcVar3.a;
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
        this.d = d(crcVar.c, crcVar.d);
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
        crc crcVar = this.c;
        if (crcVar == null) {
            return false;
        }
        brc brcVar = crcVar.b;
        Boolean bool = brcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(brcVar.g.a());
            brcVar.n = bool;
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
            crc crcVar = this.c;
            crc crcVar2 = new crc();
            crcVar2.c = null;
            crcVar2.d = w;
            if (crcVar != null) {
                crcVar2.a = crcVar.a;
                brc brcVar = new brc(crcVar.b);
                crcVar2.b = brcVar;
                if (crcVar.b.e != null) {
                    brcVar.e = new Paint(crcVar.b.e);
                }
                if (crcVar.b.d != null) {
                    crcVar2.b.d = new Paint(crcVar.b.d);
                }
                crcVar2.c = crcVar.c;
                crcVar2.d = crcVar.d;
                crcVar2.e = crcVar.e;
            }
            this.c = crcVar2;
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
        crc crcVar = this.c;
        ColorStateList colorStateList = crcVar.c;
        if (colorStateList == null || (mode = crcVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        brc brcVar = crcVar.b;
        Boolean bool = brcVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(brcVar.g.a());
            brcVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = crcVar.b.g.b(iArr);
            crcVar.k |= b;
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

    @Override // as2, android.graphics.drawable.Drawable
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

    @Override // as2, android.graphics.drawable.Drawable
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
        crc crcVar = this.c;
        if (crcVar.c != colorStateList) {
            crcVar.c = colorStateList;
            this.d = d(colorStateList, crcVar.d);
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
        crc crcVar = this.c;
        if (crcVar.d != mode) {
            crcVar.d = mode;
            this.d = d(crcVar.c, mode);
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

    public erc(crc crcVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = crcVar;
        this.d = d(crcVar.c, crcVar.d);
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
