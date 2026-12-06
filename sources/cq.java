// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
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
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class cq implements sj0, cw4, gla {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public cq(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = il0.y;
                this.c = new ps5[i];
                this.d = new Bitmap[i];
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        r0 = new et4(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
    
        r0 = new et4(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r9.size() <= 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r0 = new et4(r9, r7);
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
    
        r17 = (int[]) r0.b;
        r18 = (float[]) r0.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0208, code lost:
    
        if (r13 == 1) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x020a, code lost:
    
        if (r13 == 2) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x020c, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x021d, code lost:
    
        r12 = new android.graphics.LinearGradient(r21, r24, r25, r16, r17, r18, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0268, code lost:
    
        return new cq(r12, (java.lang.Object) null, 0, (byte) 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0217, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x021a, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0221, code lost:
    
        r12 = new android.graphics.SweepGradient(r8, r12, (int[]) r0.b, (float[]) r0.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0234, code lost:
    
        if (r23 <= 0.0f) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0236, code lost:
    
        r21 = (int[]) r0.b;
        r22 = (float[]) r0.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0246, code lost:
    
        if (r13 == 1) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0248, code lost:
    
        if (r13 == 2) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x024a, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x025b, code lost:
    
        r12 = new android.graphics.RadialGradient(r8, r12, r23, r21, r22, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0255, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0258, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0270, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e7, code lost:
    
        if (r19 == false) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static cq g(Resources resources, int i, Resources.Theme theme) {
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
                        ColorStateList b2 = po2.b(resources, xml, asAttributeSet, theme);
                        return new cq(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = maf.d(resources, theme, asAttributeSet, v89.d);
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
                        TypedArray d2 = maf.d(resources, theme, asAttributeSet, v89.e);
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

    @Override // gla
    public final boolean A() {
        rr7 rr7Var = (rr7) this.d;
        rr7Var.E1(rr7Var.D0(this.b, (k97) this.c, "forward", "copy_link"));
        return false;
    }

    public final void B(int i, long j, n63 n63Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new zk(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new uc4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(n63Var);
        ((ValueAnimator) this.c).start();
    }

    public final void C(long j, int i, long j2) {
        xx6 xx6Var = new xx6(1, i, null, 3, null, dkc.i0(j), dkc.i0(j2));
        j47 j47Var = (j47) this.c;
        j47Var.getClass();
        h(new gw2((Object) this, (Object) j47Var, (Object) xx6Var, (byte) 18));
    }

    public final void D(String str, eb4 eb4Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                s37.b("cannot store more than MAX_VALUE elements");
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
        objArr[i5 + 1] = eb4Var;
        this.b = i4 + 1;
    }

    public final void a(int i, int i2) {
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < il0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new k00(bitmap2, (byte) 10));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            ps5[] ps5VarArr = (ps5[]) this.c;
            if (ps5VarArr[i4] == null) {
                ps5VarArr[i4] = new ps5((i2 * i) << 1);
            }
        }
    }

    @Override // sj0
    public final rj0 b(hd3 hd3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = hd3Var.d;
                long j4 = j(hd3Var);
                long f = hd3Var.f();
                hd3Var.a(Math.max(6, ((kn4) this.c).c), false);
                long j5 = j(hd3Var);
                return (j4 > j || j5 <= j) ? j5 <= j ? new rj0(j5, -2, hd3Var.f()) : new rj0(j4, -1, j3) : new rj0(-9223372036854775807L, 0, f);
            default:
                long j6 = hd3Var.d;
                int min = (int) Math.min(112800L, hd3Var.c - j6);
                r48 r48Var = (r48) this.d;
                r48Var.K(min);
                hd3Var.d(r48Var.a, 0, min, false);
                int i = r48Var.c;
                long j7 = -1;
                long j8 = -1;
                long j9 = -9223372036854775807L;
                while (true) {
                    if (r48Var.a() >= 188) {
                        byte[] bArr = r48Var.a;
                        int i2 = r48Var.b;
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
                        int i3 = i2 + yt7.R2;
                        if (i3 <= i) {
                            long a = faf.a(r48Var, i2, this.b);
                            if (a != j2) {
                                long b = ((o0c) this.c).b(a);
                                if (b > j) {
                                    return j9 == j2 ? new rj0(b, -1, j6) : new rj0(-9223372036854775807L, 0, j6 + j8);
                                }
                                j9 = b;
                                if (100000 + j9 > j) {
                                    return new rj0(-9223372036854775807L, 0, j6 + i2);
                                }
                                j8 = i2;
                            }
                            r48Var.N(i3);
                            j7 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j9 != j2 ? new rj0(j9, -2, j6 + j7) : rj0.d;
        }
    }

    @Override // sj0
    public final void c() {
        switch (this.a) {
            case 4:
                break;
            default:
                r48 r48Var = (r48) this.d;
                byte[] bArr = dkc.b;
                r48Var.L(bArr.length, bArr);
                break;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            jt3.a(drawable);
            k54 k54Var = (k54) this.d;
            if (k54Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = xp.b;
                xk9.n(drawable, k54Var, drawableState);
            }
        }
    }

    public final ng9 e(boolean z) {
        bt5 bt5Var;
        bt5 bt5Var2;
        if (z && (bt5Var2 = (bt5) this.d) != null) {
            throw bt5Var2.a();
        }
        ng9 g = ng9.g(this.b, (Object[]) this.c, this);
        if (!z || (bt5Var = (bt5) this.d) == null) {
            return g;
        }
        throw bt5Var.a();
    }

    public ct5 f() {
        return e(false);
    }

    public final void h(ov2 ov2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            m47 m47Var = (m47) it.next();
            dkc.X(m47Var.a, new qq6((Object) ov2Var, (Object) m47Var.b, (byte) 16));
        }
    }

    public final void i(int i, or4 or4Var, int i2, Object obj, long j) {
        h(new ir6(this, new xx6(1, i, or4Var, i2, obj, dkc.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long j(hd3 hd3Var) {
        long j;
        boolean a;
        int h;
        long j2 = hd3Var.c;
        z21 z21Var = (z21) this.d;
        kn4 kn4Var = (kn4) this.c;
        while (true) {
            if (hd3Var.f() >= j2 - 6) {
                j = 6;
                break;
            }
            int i = this.b;
            long f = hd3Var.f();
            r48 r48Var = new r48(17);
            hd3Var.d(r48Var.a, 0, 2, false);
            if (r48Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                hd3Var.f = 0;
                hd3Var.a((int) (f - hd3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = r48Var.a;
                int i2 = 0;
                j = 6;
                while (i2 < 15 && (h = hd3Var.h(2 + i2, 15 - i2, bArr)) != -1) {
                    i2 += h;
                }
                r48Var.M(i2 + 2);
                hd3Var.f = 0;
                hd3Var.a((int) (f - hd3Var.d), false);
                a = eue.a(r48Var, kn4Var, i, z21Var);
            }
            if (a) {
                break;
            }
            hd3Var.a(1, false);
        }
        if (hd3Var.f() < j2 - j) {
            return z21Var.a;
        }
        hd3Var.a((int) (j2 - hd3Var.f()), false);
        return kn4Var.j;
    }

    public final Object l(int i) {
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

    public final String m() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.c)[i2];
            if (obj instanceof tfa) {
                tfa tfaVar = (tfa) obj;
                boolean a = dw5.a(tfaVar.e(), llb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(tfaVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != ol7.c) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public final boolean n() {
        ColorStateList colorStateList;
        return ((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful();
    }

    public final void o(ze6 ze6Var, int i, int i2, or4 or4Var, int i3, Object obj, long j, long j2) {
        h(new l47(this, ze6Var, new xx6(i, i2, or4Var, i3, obj, dkc.i0(j), dkc.i0(j2)), (byte) 1));
    }

    @Override // cw4
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        e37 e37Var = (e37) this.d;
        m27 m27Var = e37Var.j;
        l17 l17Var = (l17) this.c;
        int i = this.b;
        m27Var.getClass();
        m27 m27Var2 = e37Var.j;
        if (i == -1) {
            m27Var2.t();
            m27Var2.t.w0(list);
        } else {
            m27Var2.t();
            m27Var2.t.Z(i, list);
        }
        sm8 sm8Var = new sm8();
        sm8Var.a.b(20);
        sm8Var.b();
        m27Var2.n(l17Var);
    }

    public final void p(ze6 ze6Var, int i) {
        q(ze6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(ze6 ze6Var, int i, int i2, or4 or4Var, int i3, Object obj, long j, long j2) {
        h(new l47(this, ze6Var, new xx6(i, i2, or4Var, i3, obj, dkc.i0(j), dkc.i0(j2)), (byte) 0));
    }

    public final void r(ze6 ze6Var, int i, int i2, or4 or4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new gg(this, ze6Var, new xx6(i, i2, or4Var, i3, obj, dkc.i0(j), dkc.i0(j2)), iOException, z));
    }

    public final void t(ze6 ze6Var, int i, IOException iOException, boolean z) {
        r(ze6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return m();
            default:
                return super.toString();
        }
    }

    public final void u(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = y89.f;
        ou9 v = ou9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        gpc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = pzd.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                jt3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.n(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(jt3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            v.y();
        }
    }

    public final void v(ze6 ze6Var, int i, int i2, or4 or4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new sn((Object) this, (Object) ze6Var, (Object) new xx6(i, i2, or4Var, i3, obj, dkc.i0(j), dkc.i0(j2)), i4, (byte) 5));
    }

    public cq x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, rs5.b(objArr.length, i));
        }
        z4e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public cq y(Set set) {
        if (er8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, rs5.b(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            x(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final void z(int i) {
        B(i, 200L, n63.f);
    }

    private final void w() {
    }

    @Override // gla
    public final void s() {
    }

    @Override // cw4
    public final void k(Throwable th) {
    }

    public cq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 18;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ cq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ cq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public cq(ce9 ce9Var) {
        this.a = (byte) 12;
        this.d = ce9Var;
    }

    public cq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public cq(kw9 kw9Var) {
        this.a = (byte) 14;
        this.c = new SparseArray();
        this.d = kw9Var;
        this.b = -1;
    }

    public cq(kn4 kn4Var, int i) {
        this.a = (byte) 4;
        this.c = kn4Var;
        this.b = i;
        this.d = new z21();
    }

    public cq(int i, o0c o0cVar) {
        this.a = (byte) 16;
        this.b = i;
        this.c = o0cVar;
        this.d = new r48();
    }

    public cq(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public /* synthetic */ cq(byte b, boolean z) {
        this.a = b;
    }

    public cq(or4 or4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = or4Var;
        this.b = i;
        this.d = str;
    }

    public cq(e37 e37Var, l17 l17Var, int i) {
        this.a = (byte) 8;
        this.d = e37Var;
        this.c = l17Var;
        this.b = i;
    }
}
