// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.Xml;
import android.widget.ImageView;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class jr implements gl0, x15, rva {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public jr(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = bn0.y;
                this.c = new j06[i];
                this.d = new Bitmap[i];
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        r0 = new uc(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
    
        r0 = new uc(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r9.size() <= 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r0 = new uc(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01e3, code lost:
    
        if (r0 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01f5, code lost:
    
        if (r10 == 1) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01f8, code lost:
    
        if (r10 == 2) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01fa, code lost:
    
        r1 = r0.a;
        r0 = r0.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0200, code lost:
    
        if (r13 == 1) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0202, code lost:
    
        if (r13 == 2) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0204, code lost:
    
        r2 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0219, code lost:
    
        r12 = new android.graphics.LinearGradient(r21, r24, r25, r16, r1, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x025c, code lost:
    
        return new jr(r12, (java.lang.Object) null, 0, (byte) 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0213, code lost:
    
        r2 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0216, code lost:
    
        r2 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x021d, code lost:
    
        r12 = new android.graphics.SweepGradient(r8, r12, r0.a, r0.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x022c, code lost:
    
        if (r23 <= 0.0f) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x022e, code lost:
    
        r1 = r0.a;
        r0 = r0.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0236, code lost:
    
        if (r13 == 1) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0238, code lost:
    
        if (r13 == 2) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x023a, code lost:
    
        r2 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x024f, code lost:
    
        r12 = new android.graphics.RadialGradient(r8, r12, r23, r1, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0249, code lost:
    
        r2 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x024c, code lost:
    
        r2 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0264, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e7, code lost:
    
        if (r19 == false) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jr h(Resources resources, int i, Resources.Theme theme) {
        int next;
        float f;
        int i2;
        float f2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                String name = xml.getName();
                name.getClass();
                byte b = 3;
                Object obj = null;
                if (!name.equals("gradient")) {
                    if (name.equals("selector")) {
                        ColorStateList b2 = er2.b(resources, xml, asAttributeSet, theme);
                        return new jr(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = p8h.d(resources, theme, asAttributeSet, ii9.d);
                float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? d.getFloat(8, 0.0f) : 0.0f;
                float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? d.getFloat(9, 0.0f) : 0.0f;
                float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? d.getFloat(10, 0.0f) : 0.0f;
                float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? d.getFloat(11, 0.0f) : 0.0f;
                float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? d.getFloat(3, 0.0f) : 0.0f;
                float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? d.getFloat(4, 0.0f) : 0.0f;
                int i3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", TeXSymbolParser.TYPE_ATTR) != null ? d.getInt(2, 0) : 0;
                int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? d.getColor(0, 0) : 0;
                boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
                int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? d.getColor(7, 0) : 0;
                int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? d.getColor(1, 0) : 0;
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null) {
                    f = f3;
                    i2 = d.getInt(6, 0);
                } else {
                    f = f3;
                    i2 = 0;
                }
                float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? d.getFloat(5, 0.0f) : 0.0f;
                d.recycle();
                int depth = xml.getDepth() + 1;
                ArrayList arrayList = new ArrayList(20);
                float f10 = f9;
                ArrayList arrayList2 = new ArrayList(20);
                while (true) {
                    int next2 = xml.next();
                    float f11 = f4;
                    if (next2 == 1) {
                        f2 = f5;
                        break;
                    }
                    int depth2 = xml.getDepth();
                    f2 = f5;
                    if (depth2 < depth && next2 == 3) {
                        break;
                    }
                    if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                        TypedArray d2 = p8h.d(resources, theme, asAttributeSet, ii9.e);
                        boolean hasValue = d2.hasValue(0);
                        boolean hasValue2 = d2.hasValue(1);
                        if (!hasValue || !hasValue2) {
                            break;
                        }
                        int color4 = d2.getColor(0, 0);
                        float f12 = d2.getFloat(1, 0.0f);
                        d2.recycle();
                        arrayList2.add(Integer.valueOf(color4));
                        arrayList.add(Float.valueOf(f12));
                    }
                    f4 = f11;
                    f5 = f2;
                }
                throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    public static void k(Canvas canvas, pn pnVar, a34 a34Var, float f) {
        if (pnVar != null) {
            pnVar.setAlpha((int) (f * 255.0f));
            pnVar.draw(canvas);
        } else if (a34Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = a34Var.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), a34Var.f.w());
            a34Var.f.setAlpha(f);
            a34Var.f.g(canvas);
            canvas.restore();
        }
    }

    public final void A(int i) {
        B(i, 200L, c93.f);
    }

    public final void B(int i, long j, c93 c93Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new em(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new xh4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(c93Var);
        ((ValueAnimator) this.c).start();
    }

    public final void C(long j, int i, long j2) {
        b67 b67Var = new b67(1, i, null, 3, null, ufe.n0(j), ufe.n0(j2));
        jc7 jc7Var = (jc7) this.c;
        jc7Var.getClass();
        i(new vy2((Object) this, (Object) jc7Var, (Object) b67Var, (byte) 18));
    }

    public final void D(String str, hg4 hg4Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                ns7.j("cannot store more than MAX_VALUE elements");
                return;
            }
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                i3 = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (i3 < 0) {
                i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            objArr = Arrays.copyOf(objArr, i3);
            this.c = objArr;
        }
        int i4 = this.b;
        int i5 = i4 << 1;
        objArr[i5] = str;
        objArr[i5 + 1] = hg4Var;
        this.b = i4 + 1;
    }

    public final void a(int i, int i2) {
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        byte b = 0;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < bn0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new xm0(bitmap2, b));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            j06[] j06VarArr = (j06[]) this.c;
            if (j06VarArr[i4] == null) {
                j06VarArr[i4] = new j06((i2 * i) << 1);
            }
        }
    }

    @Override // gl0
    public final fl0 b(og3 og3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = og3Var.d;
                long l = l(og3Var);
                long h = og3Var.h();
                og3Var.a(Math.max(6, ((us4) this.c).c), false);
                long l2 = l(og3Var);
                return (l > j || l2 <= j) ? l2 <= j ? new fl0(l2, -2, og3Var.h()) : new fl0(l, -1, j3) : new fl0(-9223372036854775807L, 0, h);
            default:
                long j4 = og3Var.d;
                int min = (int) Math.min(112800L, og3Var.c - j4);
                td8 td8Var = (td8) this.d;
                td8Var.K(min);
                og3Var.e(td8Var.a, 0, min, false);
                int i = td8Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (td8Var.a() >= 188) {
                        byte[] bArr = td8Var.a;
                        int i2 = td8Var.b;
                        while (true) {
                            if (i2 < i) {
                                j2 = -9223372036854775807L;
                                if (bArr[i2] != 71) {
                                    i2++;
                                }
                            } else {
                                j2 = -9223372036854775807L;
                            }
                        }
                        int i3 = i2 + q28.R2;
                        if (i3 <= i) {
                            long a = l8h.a(td8Var, i2, this.b);
                            if (a != j2) {
                                long b = ((lvd) this.c).b(a);
                                if (b > j) {
                                    return j7 == j2 ? new fl0(b, -1, j4) : new fl0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new fl0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            td8Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j7 != j2 ? new fl0(j7, -2, j4 + j5) : fl0.d;
        }
    }

    @Override // gl0
    public final void c() {
        switch (this.a) {
            case 5:
                break;
            default:
                td8 td8Var = (td8) this.d;
                byte[] bArr = ufe.b;
                td8Var.L(bArr.length, bArr);
                break;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            sx3.a(drawable);
            w94 w94Var = (w94) this.d;
            if (w94Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = er.b;
                du9.n(drawable, w94Var, drawableState);
            }
        }
    }

    public final zp9 e(boolean z) {
        u06 u06Var;
        u06 u06Var2;
        if (z && (u06Var2 = (u06) this.d) != null) {
            throw u06Var2.a();
        }
        zp9 j = zp9.j(this.b, (Object[]) this.c, this);
        if (!z || (u06Var = (u06) this.d) == null) {
            return j;
        }
        throw u06Var.a();
    }

    public v06 f() {
        return e(false);
    }

    public final void i(ey2 ey2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            mc7 mc7Var = (mc7) it.next();
            ufe.c0(mc7Var.a, new bt6((Object) ey2Var, (Object) mc7Var.b, (byte) 28));
        }
    }

    public final void j(int i, bx4 bx4Var, int i2, Object obj, long j) {
        i(new rt6(this, new b67(1, i, bx4Var, i2, obj, ufe.n0(j), -9223372036854775807L), (byte) 11));
    }

    public final long l(og3 og3Var) {
        long j;
        boolean a;
        int f;
        long j2 = og3Var.c;
        p41 p41Var = (p41) this.d;
        us4 us4Var = (us4) this.c;
        while (true) {
            if (og3Var.h() >= j2 - 6) {
                j = 6;
                break;
            }
            int i = this.b;
            long h = og3Var.h();
            td8 td8Var = new td8(17);
            og3Var.e(td8Var.a, 0, 2, false);
            if (td8Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                og3Var.f = 0;
                og3Var.a((int) (h - og3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = td8Var.a;
                int i2 = 0;
                j = 6;
                while (i2 < 15 && (f = og3Var.f(2 + i2, 15 - i2, bArr)) != -1) {
                    i2 += f;
                }
                td8Var.M(i2 + 2);
                og3Var.f = 0;
                og3Var.a((int) (h - og3Var.d), false);
                a = usg.a(td8Var, us4Var, i, p41Var);
            }
            if (a) {
                break;
            }
            og3Var.a(1, false);
        }
        if (og3Var.h() < j2 - j) {
            return p41Var.a;
        }
        og3Var.a((int) (j2 - og3Var.h()), false);
        return us4Var.j;
    }

    public final Object m(int i) {
        SparseArray sparseArray = (SparseArray) this.c;
        if (this.b == -1) {
            this.b = 0;
        }
        while (true) {
            int i2 = this.b;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.b--;
        }
        while (this.b < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.b + 1)) {
            this.b++;
        }
        return sparseArray.valueAt(this.b);
    }

    public final String n() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.c)[i2];
            if (obj instanceof ypa) {
                ypa ypaVar = (ypa) obj;
                boolean a = g46.a(ypaVar.e(), owb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(ypaVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != jgg.b) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public final boolean o() {
        ColorStateList colorStateList;
        return ((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful();
    }

    @Override // x15
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        eb7 eb7Var = (eb7) this.d;
        ma7 ma7Var = eb7Var.j;
        l97 l97Var = (l97) this.c;
        int i = this.b;
        ma7Var.getClass();
        ma7 ma7Var2 = eb7Var.j;
        if (i == -1) {
            ma7Var2.t();
            ma7Var2.t.w0(list);
        } else {
            ma7Var2.t();
            ma7Var2.t.Z(i, list);
        }
        uv8 uv8Var = new uv8();
        uv8Var.a.b(20);
        uv8Var.b();
        ma7Var2.n(l97Var);
    }

    public final void p(in6 in6Var, int i, int i2, bx4 bx4Var, int i3, Object obj, long j, long j2) {
        i(new lc7(this, in6Var, new b67(i, i2, bx4Var, i3, obj, ufe.n0(j), ufe.n0(j2)), (byte) 1));
    }

    public final void q(in6 in6Var, int i) {
        r(in6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void r(in6 in6Var, int i, int i2, bx4 bx4Var, int i3, Object obj, long j, long j2) {
        i(new lc7(this, in6Var, new b67(i, i2, bx4Var, i3, obj, ufe.n0(j), ufe.n0(j2)), (byte) 0));
    }

    @Override // rva
    public final boolean r0() {
        k08 k08Var = (k08) this.d;
        k08Var.O1(k08Var.M0(this.b, (hh7) this.c, "forward", "copy_link"));
        return false;
    }

    public final void s(in6 in6Var, int i, int i2, bx4 bx4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        i(new mh(this, in6Var, new b67(i, i2, bx4Var, i3, obj, ufe.n0(j), ufe.n0(j2)), iOException, z));
    }

    public final void t(in6 in6Var, int i, IOException iOException, boolean z) {
        s(in6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return n();
            default:
                return super.toString();
        }
    }

    public final void u(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = li9.f;
        sg8 T = sg8.T(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) T.c;
        dme.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) T.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = gxf.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                sx3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(T.H(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(sx3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            T.X();
        }
    }

    public final void v(in6 in6Var, int i, int i2, bx4 bx4Var, int i3, Object obj, long j, long j2, int i4) {
        i(new ap((Object) this, (Object) in6Var, (Object) new b67(i, i2, bx4Var, i3, obj, ufe.n0(j), ufe.n0(j2)), i4, (byte) 5));
    }

    public jr x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, l06.b(objArr.length, i));
        }
        l4g.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public jr y(Set set) {
        if (g09.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, l06.b(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            x(entry.getKey(), entry.getValue());
        }
        return this;
    }

    private final void w() {
    }

    @Override // rva
    public final void z() {
    }

    @Override // x15
    public final void g(Throwable th) {
    }

    public jr(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 20;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ jr(pn9 pn9Var, byte b) {
        this.a = b;
        this.d = pn9Var;
    }

    public /* synthetic */ jr(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ jr(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public jr(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public jr(ku9 ku9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = ku9Var;
        this.b = -1;
    }

    public jr(us4 us4Var, int i) {
        this.a = (byte) 5;
        this.c = us4Var;
        this.b = i;
        this.d = new p41();
    }

    public jr(int i, lvd lvdVar) {
        this.a = (byte) 18;
        this.b = i;
        this.c = lvdVar;
        this.d = new td8();
    }

    public jr(int i, dqb dqbVar, s63 s63Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = dqbVar;
        this.d = s63Var;
    }

    public jr(int i) {
        this.a = (byte) 6;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public /* synthetic */ jr(byte b, boolean z) {
        this.a = b;
    }

    public jr(bx4 bx4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = bx4Var;
        this.b = i;
        this.d = str;
    }

    public jr(eb7 eb7Var, l97 l97Var, int i) {
        this.a = (byte) 9;
        this.d = eb7Var;
        this.c = l97Var;
        this.b = i;
    }
}
