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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class snc extends cs2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public qnc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public snc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        qnc qncVar = new qnc();
        qncVar.c = null;
        qncVar.d = w;
        qncVar.b = new pnc();
        this.c = qncVar;
    }

    public static snc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            snc sncVar = new snc();
            ThreadLocal threadLocal = pm9.a;
            sncVar.b = resources.getDrawable(i, theme);
            new rnc(((Drawable) sncVar.b).getConstantState());
            return sncVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    snc sncVar2 = new snc();
                    sncVar2.inflate(resources, xml, asAttributeSet, theme);
                    return sncVar2;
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
        qnc qncVar = this.c;
        Bitmap bitmap = qncVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != qncVar.f.getHeight()) {
            qncVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            qncVar.k = true;
        }
        boolean z = this.h;
        qnc qncVar2 = this.c;
        if (!z) {
            qncVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(qncVar2.f);
            pnc pncVar = qncVar2.b;
            pncVar.a(pncVar.g, pnc.p, canvas2, min, min2);
        } else if (qncVar2.k || qncVar2.g != qncVar2.c || qncVar2.h != qncVar2.d || qncVar2.j != qncVar2.e || qncVar2.i != qncVar2.b.getRootAlpha()) {
            qnc qncVar3 = this.c;
            qncVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(qncVar3.f);
            pnc pncVar2 = qncVar3.b;
            pncVar2.a(pncVar2.g, pnc.p, canvas3, min, min2);
            qnc qncVar4 = this.c;
            qncVar4.g = qncVar4.c;
            qncVar4.h = qncVar4.d;
            qncVar4.i = qncVar4.b.getRootAlpha();
            qncVar4.j = qncVar4.e;
            qncVar4.k = false;
        }
        qnc qncVar5 = this.c;
        if (qncVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (qncVar5.l == null) {
                Paint paint2 = new Paint();
                qncVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            qncVar5.l.setAlpha(qncVar5.b.getRootAlpha());
            qncVar5.l.setColorFilter(colorFilter);
            paint = qncVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(qncVar5.f, (Rect) null, rect, paint);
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
            return new rnc(((Drawable) this.b).getConstantState());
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
        qnc qncVar = this.c;
        qncVar.b = new pnc();
        TypedArray d = tcf.d(resources, theme, attributeSet, af0.b);
        qnc qncVar2 = this.c;
        pnc pncVar = qncVar2.b;
        int i3 = !tcf.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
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
        qncVar2.d = mode;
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
            qncVar2.c = colorStateList2;
        }
        boolean z = qncVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        qncVar2.e = z;
        float f = pncVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        pncVar.j = f;
        float f2 = pncVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        pncVar.k = f2;
        if (pncVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        pncVar.h = d.getDimension(3, pncVar.h);
        float dimension = d.getDimension(2, pncVar.i);
        pncVar.i = dimension;
        if (pncVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = pncVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        pncVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            pncVar.m = string;
            pncVar.o.put(string, pncVar);
        }
        d.recycle();
        qncVar.a = getChangingConfigurations();
        qncVar.k = true;
        qnc qncVar3 = this.c;
        pnc pncVar2 = qncVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        mnc mncVar = pncVar2.g;
        pt ptVar = pncVar2.o;
        arrayDeque.push(mncVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                mnc mncVar2 = (mnc) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    lnc lncVar = new lnc();
                    lncVar.e = 0.0f;
                    lncVar.g = 1.0f;
                    lncVar.h = 1.0f;
                    lncVar.i = 0.0f;
                    lncVar.j = 1.0f;
                    lncVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    lncVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    lncVar.m = join;
                    lncVar.n = 4.0f;
                    TypedArray d2 = tcf.d(resources, theme, attributeSet, af0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            lncVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            lncVar.a = l6f.c(string3);
                        }
                        lncVar.f = tcf.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = lncVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        lncVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        lncVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? lncVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        lncVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? lncVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = lncVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        lncVar.n = f4;
                        lncVar.d = tcf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = lncVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        lncVar.g = f5;
                        float f6 = lncVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        lncVar.e = f6;
                        float f7 = lncVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        lncVar.j = f7;
                        float f8 = lncVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        lncVar.k = f8;
                        float f9 = lncVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        lncVar.i = f9;
                        int i8 = lncVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        lncVar.c = i8;
                    }
                    d2.recycle();
                    mncVar2.b.add(lncVar);
                    if (lncVar.getPathName() != null) {
                        ptVar.put(lncVar.getPathName(), lncVar);
                    }
                    qncVar3.a = qncVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    knc kncVar = new knc();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = tcf.d(resources, theme, attributeSet, af0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            kncVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            kncVar.a = l6f.c(string5);
                        }
                        kncVar.c = !tcf.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    mncVar2.b.add(kncVar);
                    if (kncVar.getPathName() != null) {
                        ptVar.put(kncVar.getPathName(), kncVar);
                    }
                    qncVar3.a = qncVar3.a;
                } else if ("group".equals(name)) {
                    mnc mncVar3 = new mnc();
                    TypedArray d4 = tcf.d(resources, theme, attributeSet, af0.c);
                    float f10 = mncVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    mncVar3.c = f10;
                    mncVar3.d = d4.getFloat(1, mncVar3.d);
                    mncVar3.e = d4.getFloat(2, mncVar3.e);
                    float f11 = mncVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    mncVar3.f = f11;
                    float f12 = mncVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    mncVar3.g = f12;
                    float f13 = mncVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    mncVar3.h = f13;
                    float f14 = mncVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    mncVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        mncVar3.k = string6;
                    }
                    mncVar3.c();
                    d4.recycle();
                    mncVar2.b.add(mncVar3);
                    arrayDeque.push(mncVar3);
                    if (mncVar3.getGroupName() != null) {
                        ptVar.put(mncVar3.getGroupName(), mncVar3);
                    }
                    qncVar3.a = qncVar3.a;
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
        this.d = d(qncVar.c, qncVar.d);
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
        qnc qncVar = this.c;
        if (qncVar == null) {
            return false;
        }
        pnc pncVar = qncVar.b;
        Boolean bool = pncVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(pncVar.g.a());
            pncVar.n = bool;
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
            qnc qncVar = this.c;
            qnc qncVar2 = new qnc();
            qncVar2.c = null;
            qncVar2.d = w;
            if (qncVar != null) {
                qncVar2.a = qncVar.a;
                pnc pncVar = new pnc(qncVar.b);
                qncVar2.b = pncVar;
                if (qncVar.b.e != null) {
                    pncVar.e = new Paint(qncVar.b.e);
                }
                if (qncVar.b.d != null) {
                    qncVar2.b.d = new Paint(qncVar.b.d);
                }
                qncVar2.c = qncVar.c;
                qncVar2.d = qncVar.d;
                qncVar2.e = qncVar.e;
            }
            this.c = qncVar2;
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
        qnc qncVar = this.c;
        ColorStateList colorStateList = qncVar.c;
        if (colorStateList == null || (mode = qncVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        pnc pncVar = qncVar.b;
        Boolean bool = pncVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(pncVar.g.a());
            pncVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = qncVar.b.g.b(iArr);
            qncVar.k |= b;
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
        qnc qncVar = this.c;
        if (qncVar.c != colorStateList) {
            qncVar.c = colorStateList;
            this.d = d(colorStateList, qncVar.d);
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
        qnc qncVar = this.c;
        if (qncVar.d != mode) {
            qncVar.d = mode;
            this.d = d(qncVar.c, mode);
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

    public snc(qnc qncVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = qncVar;
        this.d = d(qncVar.c, qncVar.d);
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
