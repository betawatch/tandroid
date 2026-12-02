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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class jp implements zi0, uu4, zia {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public jp(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.c = new ek0();
                break;
            case 18:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = pk0.y;
                this.c = new fr5[i];
                this.d = new Bitmap[i];
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        r0 = new zo4(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
    
        r0 = new zo4(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r9.size() <= 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r0 = new zo4(r9, r7);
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
    
        return new jp(r12, (java.lang.Object) null, 0, (byte) 3);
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
    public static jp g(Resources resources, int i, Resources.Theme theme) {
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
                        ColorStateList b2 = xn2.b(resources, xml, asAttributeSet, theme);
                        return new jp(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = m7f.d(resources, theme, asAttributeSet, l69.d);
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
                        TypedArray d2 = m7f.d(resources, theme, asAttributeSet, l69.e);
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

    public final void A(int i, long j, q53 q53Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new kk(this, iArr, (byte) 25));
        ((ValueAnimator) this.c).addListener(new vb9(this, i, iArr));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(q53Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        mw6 mw6Var = new mw6(1, i, null, 3, null, mhc.i0(j), mhc.i0(j2));
        y27 y27Var = (y27) this.c;
        y27Var.getClass();
        h(new iv2((Object) this, (Object) y27Var, (Object) mw6Var, (byte) 18));
    }

    public final void C(String str, ga4 ga4Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                h27.c("cannot store more than MAX_VALUE elements");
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
        objArr[i5 + 1] = ga4Var;
        this.b = i4 + 1;
    }

    @Override // zia
    public final boolean G() {
        hq7 hq7Var = (hq7) this.d;
        hq7Var.d1(hq7Var.t0(this.b, (z77) this.c, "forward", "copy_link"));
        return false;
    }

    public final void a(int i, int i2) {
        int i3 = (i2 << 16) + i;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < pk0.y; i4++) {
            if (z || ((Bitmap[]) this.d)[i4] == null) {
                Bitmap bitmap = ((Bitmap[]) this.d)[i4];
                if (bitmap != null) {
                    Utilities.e.c(new rz(bitmap, (byte) 10));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            fr5[] fr5VarArr = (fr5[]) this.c;
            if (fr5VarArr[i4] == null) {
                fr5VarArr[i4] = new fr5((i2 * i) << 1);
            }
        }
    }

    @Override // zi0
    public final yi0 b(ic3 ic3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = ic3Var.d;
                long k = k(ic3Var);
                long e = ic3Var.e();
                ic3Var.a(Math.max(6, ((em4) this.c).c), false);
                long k2 = k(ic3Var);
                return (k > j || k2 <= j) ? k2 <= j ? new yi0(k2, -2, ic3Var.e()) : new yi0(k, -1, j3) : new yi0(-9223372036854775807L, 0, e);
            default:
                long j4 = ic3Var.d;
                int min = (int) Math.min(112800L, ic3Var.c - j4);
                n28 n28Var = (n28) this.d;
                n28Var.K(min);
                ic3Var.d(n28Var.a, 0, min, false);
                int i = n28Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (n28Var.a() >= 188) {
                        byte[] bArr = n28Var.a;
                        int i2 = n28Var.b;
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
                        int i3 = i2 + or7.R2;
                        if (i3 <= i) {
                            long a = h7f.a(n28Var, i2, this.b);
                            if (a != j2) {
                                long b = ((zxb) this.c).b(a);
                                if (b > j) {
                                    return j7 == j2 ? new yi0(b, -1, j4) : new yi0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new yi0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            n28Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j7 != j2 ? new yi0(j7, -2, j4 + j5) : yi0.d;
        }
    }

    @Override // zi0
    public final void c() {
        switch (this.a) {
            case 4:
                break;
            default:
                n28 n28Var = (n28) this.d;
                byte[] bArr = mhc.b;
                n28Var.L(bArr.length, bArr);
                break;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            js3.a(drawable);
            k44 k44Var = (k44) this.d;
            if (k44Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = ep.b;
                qi9.n(drawable, k44Var, drawableState);
            }
        }
    }

    public final ie9 e(boolean z) {
        rr5 rr5Var;
        rr5 rr5Var2;
        if (z && (rr5Var2 = (rr5) this.d) != null) {
            throw rr5Var2.a();
        }
        ie9 g = ie9.g(this.b, (Object[]) this.c, this);
        if (!z || (rr5Var = (rr5) this.d) == null) {
            return g;
        }
        throw rr5Var.a();
    }

    public sr5 f() {
        return e(false);
    }

    public final void h(ru2 ru2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            b37 b37Var = (b37) it.next();
            mhc.X(b37Var.a, new sq6((Object) ru2Var, (Object) b37Var.b, (byte) 14));
        }
    }

    public final void i(int i, jq4 jq4Var, int i2, Object obj, long j) {
        h(new wp6(this, new mw6(1, i, jq4Var, i2, obj, mhc.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long k(ic3 ic3Var) {
        long j;
        boolean a;
        int h;
        long j2 = ic3Var.c;
        h21 h21Var = (h21) this.d;
        em4 em4Var = (em4) this.c;
        while (true) {
            if (ic3Var.e() >= j2 - 6) {
                j = 6;
                break;
            }
            int i = this.b;
            long e = ic3Var.e();
            n28 n28Var = new n28(17);
            ic3Var.d(n28Var.a, 0, 2, false);
            if (n28Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                ic3Var.f = 0;
                ic3Var.a((int) (e - ic3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = n28Var.a;
                int i2 = 0;
                j = 6;
                while (i2 < 15 && (h = ic3Var.h(2 + i2, 15 - i2, bArr)) != -1) {
                    i2 += h;
                }
                n28Var.M(i2 + 2);
                ic3Var.f = 0;
                ic3Var.a((int) (e - ic3Var.d), false);
                a = lre.a(n28Var, em4Var, i, h21Var);
            }
            if (a) {
                break;
            }
            ic3Var.a(1, false);
        }
        if (ic3Var.e() < j2 - j) {
            return h21Var.a;
        }
        ic3Var.a((int) (j2 - ic3Var.e()), false);
        return em4Var.j;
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
            if (obj instanceof mda) {
                mda mdaVar = (mda) obj;
                boolean a = uu5.a(mdaVar.e(), xib.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(mdaVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != dk7.c) {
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

    public final void o(od6 od6Var, int i, int i2, jq4 jq4Var, int i3, Object obj, long j, long j2) {
        h(new a37(this, od6Var, new mw6(i, i2, jq4Var, i3, obj, mhc.i0(j), mhc.i0(j2)), (byte) 1));
    }

    @Override // uu4
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        t17 t17Var = (t17) this.d;
        b17 b17Var = t17Var.j;
        a07 a07Var = (a07) this.c;
        int i = this.b;
        b17Var.getClass();
        b17 b17Var2 = t17Var.j;
        if (i == -1) {
            b17Var2.t();
            b17Var2.t.w0(list);
        } else {
            b17Var2.t();
            b17Var2.t.Z(i, list);
        }
        ok8 ok8Var = new ok8();
        ok8Var.a.b(20);
        ok8Var.b();
        b17Var2.n(a07Var);
    }

    public final void p(od6 od6Var, int i) {
        q(od6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(od6 od6Var, int i, int i2, jq4 jq4Var, int i3, Object obj, long j, long j2) {
        h(new a37(this, od6Var, new mw6(i, i2, jq4Var, i3, obj, mhc.i0(j), mhc.i0(j2)), (byte) 0));
    }

    public final void r(od6 od6Var, int i, int i2, jq4 jq4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new rf(this, od6Var, new mw6(i, i2, jq4Var, i3, obj, mhc.i0(j), mhc.i0(j2)), iOException, z));
    }

    public final void s(od6 od6Var, int i, IOException iOException, boolean z) {
        r(od6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void t(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = o69.f;
        is9 s = is9.s(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) s.c;
        pmc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) s.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = wwd.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                js3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(s.j(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(js3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            s.x();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return m();
            default:
                return super.toString();
        }
    }

    public final void u(od6 od6Var, int i, int i2, jq4 jq4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new zm((Object) this, (Object) od6Var, (Object) new mw6(i, i2, jq4Var, i3, obj, mhc.i0(j), mhc.i0(j2)), i4, (byte) 5));
    }

    public jp x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, hr5.b(objArr.length, i));
        }
        f2e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public jp y(Set set) {
        if (zo8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, hr5.b(objArr.length, size));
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
        A(i, 200L, q53.f);
    }

    private final void v() {
    }

    @Override // zia
    public final void w() {
    }

    @Override // uu4
    public final void j(Throwable th) {
    }

    public jp(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 19;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ jp(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ jp(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public jp(ub9 ub9Var) {
        this.a = (byte) 13;
        this.d = ub9Var;
    }

    public jp(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public jp(ew9 ew9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = ew9Var;
        this.b = -1;
    }

    public jp(em4 em4Var, int i) {
        this.a = (byte) 4;
        this.c = em4Var;
        this.b = i;
        this.d = new h21();
    }

    public jp(int i, zxb zxbVar) {
        this.a = (byte) 17;
        this.b = i;
        this.c = zxbVar;
        this.d = new n28();
    }

    public jp(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public /* synthetic */ jp(byte b, boolean z) {
        this.a = b;
    }

    public jp(jq4 jq4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = jq4Var;
        this.b = i;
        this.d = str;
    }

    public jp(t17 t17Var, a07 a07Var, int i) {
        this.a = (byte) 8;
        this.d = t17Var;
        this.c = a07Var;
        this.b = i;
    }
}
