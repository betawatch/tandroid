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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class kp implements oi0, yt4, tha {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public kp(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.c = new tj0();
                break;
            case 18:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = ek0.y;
                this.c = new jq5[i];
                this.d = new Bitmap[i];
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        r0 = new wn4(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
    
        r0 = new wn4(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r9.size() <= 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r0 = new wn4(r9, r7);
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
    
        return new kp(r12, (java.lang.Object) null, 0, (byte) 3);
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
    public static kp g(Resources resources, int i, Resources.Theme theme) {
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
                        ColorStateList b2 = en2.b(resources, xml, asAttributeSet, theme);
                        return new kp(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = g6f.d(resources, theme, asAttributeSet, h59.d);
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
                        TypedArray d2 = g6f.d(resources, theme, asAttributeSet, h59.e);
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

    public final void A(int i, long j, v43 v43Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new lk(this, iArr, (byte) 24));
        ((ValueAnimator) this.c).addListener(new a12(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(v43Var);
        ((ValueAnimator) this.c).start();
    }

    @Override // tha
    public final boolean B() {
        ep7 ep7Var = (ep7) this.d;
        ep7Var.R0(ep7Var.p0(this.b, (a77) this.c, "forward", "copy_link"));
        return false;
    }

    public final void C(long j, int i, long j2) {
        pv6 pv6Var = new pv6(1, i, null, 3, null, egc.i0(j), egc.i0(j2));
        a27 a27Var = (a27) this.c;
        a27Var.getClass();
        h(new pu2((Object) this, (Object) a27Var, (Object) pv6Var, (byte) 18));
    }

    public final void D(String str, l94 l94Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                j17.c("cannot store more than MAX_VALUE elements");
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
        objArr[i5 + 1] = l94Var;
        this.b = i4 + 1;
    }

    public final void a(int i, int i2) {
        int i3 = (i2 << 16) + i;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < ek0.y; i4++) {
            if (z || ((Bitmap[]) this.d)[i4] == null) {
                Bitmap bitmap = ((Bitmap[]) this.d)[i4];
                if (bitmap != null) {
                    Utilities.e.c(new oz(bitmap, (byte) 8));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            jq5[] jq5VarArr = (jq5[]) this.c;
            if (jq5VarArr[i4] == null) {
                jq5VarArr[i4] = new jq5((i2 * i) << 1);
            }
        }
    }

    public final void b() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            pr3.a(drawable);
            o34 o34Var = (o34) this.d;
            if (o34Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = fp.b;
                mh9.n(drawable, o34Var, drawableState);
            }
        }
    }

    @Override // oi0
    public final ni0 c(ob3 ob3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = ob3Var.d;
                long k = k(ob3Var);
                long e = ob3Var.e();
                ob3Var.a(Math.max(6, ((hl4) this.c).c), false);
                long k2 = k(ob3Var);
                return (k > j || k2 <= j) ? k2 <= j ? new ni0(k2, -2, ob3Var.e()) : new ni0(k, -1, j3) : new ni0(-9223372036854775807L, 0, e);
            default:
                long j4 = ob3Var.d;
                int min = (int) Math.min(112800L, ob3Var.c - j4);
                i18 i18Var = (i18) this.d;
                i18Var.K(min);
                ob3Var.d(i18Var.a, 0, min, false);
                int i = i18Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (i18Var.a() >= 188) {
                        byte[] bArr = i18Var.a;
                        int i2 = i18Var.b;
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
                        int i3 = i2 + lq7.R2;
                        if (i3 <= i) {
                            long a = b6f.a(i18Var, i2, this.b);
                            if (a != j2) {
                                long b = ((rwb) this.c).b(a);
                                if (b > j) {
                                    return j7 == j2 ? new ni0(b, -1, j4) : new ni0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new ni0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            i18Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j7 != j2 ? new ni0(j7, -2, j4 + j5) : ni0.d;
        }
    }

    public final dd9 d(boolean z) {
        vq5 vq5Var;
        vq5 vq5Var2;
        if (z && (vq5Var2 = (vq5) this.d) != null) {
            throw vq5Var2.a();
        }
        dd9 g = dd9.g(this.b, (Object[]) this.c, this);
        if (!z || (vq5Var = (vq5) this.d) == null) {
            return g;
        }
        throw vq5Var.a();
    }

    public wq5 e() {
        return d(false);
    }

    @Override // oi0
    public final void f() {
        switch (this.a) {
            case 4:
                break;
            default:
                i18 i18Var = (i18) this.d;
                byte[] bArr = egc.b;
                i18Var.L(bArr.length, bArr);
                break;
        }
    }

    public final void h(xt2 xt2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            d27 d27Var = (d27) it.next();
            egc.X(d27Var.a, new vp6((Object) xt2Var, (Object) d27Var.b, (byte) 15));
        }
    }

    public final void i(int i, np4 np4Var, int i2, Object obj, long j) {
        h(new yo6(this, new pv6(1, i, np4Var, i2, obj, egc.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long k(ob3 ob3Var) {
        long j;
        boolean a;
        int j2;
        long j3 = ob3Var.c;
        w11 w11Var = (w11) this.d;
        hl4 hl4Var = (hl4) this.c;
        while (true) {
            if (ob3Var.e() >= j3 - 6) {
                j = 6;
                break;
            }
            int i = this.b;
            long e = ob3Var.e();
            i18 i18Var = new i18(17);
            ob3Var.d(i18Var.a, 0, 2, false);
            if (i18Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                ob3Var.f = 0;
                ob3Var.a((int) (e - ob3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = i18Var.a;
                int i2 = 0;
                j = 6;
                while (i2 < 15 && (j2 = ob3Var.j(2 + i2, 15 - i2, bArr)) != -1) {
                    i2 += j2;
                }
                i18Var.M(i2 + 2);
                ob3Var.f = 0;
                ob3Var.a((int) (e - ob3Var.d), false);
                a = cqe.a(i18Var, hl4Var, i, w11Var);
            }
            if (a) {
                break;
            }
            ob3Var.a(1, false);
        }
        if (ob3Var.e() < j3 - j) {
            return w11Var.a;
        }
        ob3Var.a((int) (j3 - ob3Var.e()), false);
        return hl4Var.j;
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
            if (obj instanceof hca) {
                hca hcaVar = (hca) obj;
                boolean a = xt5.a(hcaVar.e(), rhb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(hcaVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != cj7.c) {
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

    public final void o(rc6 rc6Var, int i, int i2, np4 np4Var, int i3, Object obj, long j, long j2) {
        h(new c27(this, rc6Var, new pv6(i, i2, np4Var, i3, obj, egc.i0(j), egc.i0(j2)), (byte) 1));
    }

    @Override // yt4
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        v07 v07Var = (v07) this.d;
        d07 d07Var = v07Var.j;
        cz6 cz6Var = (cz6) this.c;
        int i = this.b;
        d07Var.getClass();
        d07 d07Var2 = v07Var.j;
        if (i == -1) {
            d07Var2.t();
            d07Var2.t.w0(list);
        } else {
            d07Var2.t();
            d07Var2.t.Z(i, list);
        }
        ij8 ij8Var = new ij8();
        ij8Var.a.b(20);
        ij8Var.b();
        d07Var2.n(cz6Var);
    }

    public final void p(rc6 rc6Var, int i) {
        q(rc6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(rc6 rc6Var, int i, int i2, np4 np4Var, int i3, Object obj, long j, long j2) {
        h(new c27(this, rc6Var, new pv6(i, i2, np4Var, i3, obj, egc.i0(j), egc.i0(j2)), (byte) 0));
    }

    public final void r(rc6 rc6Var, int i, int i2, np4 np4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new sf(this, rc6Var, new pv6(i, i2, np4Var, i3, obj, egc.i0(j), egc.i0(j2)), iOException, z));
    }

    public final void s(rc6 rc6Var, int i, IOException iOException, boolean z) {
        r(rc6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void t(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = k59.f;
        er9 v = er9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        hlc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = svd.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                pr3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.n(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(pr3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            v.y();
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

    public final void v(rc6 rc6Var, int i, int i2, np4 np4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new an((Object) this, (Object) rc6Var, (Object) new pv6(i, i2, np4Var, i3, obj, egc.i0(j), egc.i0(j2)), i4, (byte) 5));
    }

    public kp x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, lq5.b(objArr.length, i));
        }
        x0e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public kp y(Set set) {
        if (tn8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, lq5.b(objArr.length, size));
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
        A(i, 200L, v43.f);
    }

    private final void w() {
    }

    @Override // tha
    public final void u() {
    }

    @Override // yt4
    public final void j(Throwable th) {
    }

    public kp(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 19;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ kp(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ kp(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public kp(ra9 ra9Var) {
        this.a = (byte) 13;
        this.d = ra9Var;
    }

    public kp(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public kp(bv9 bv9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = bv9Var;
        this.b = -1;
    }

    public kp(hl4 hl4Var, int i) {
        this.a = (byte) 4;
        this.c = hl4Var;
        this.b = i;
        this.d = new w11();
    }

    public kp(int i, rwb rwbVar) {
        this.a = (byte) 17;
        this.b = i;
        this.c = rwbVar;
        this.d = new i18();
    }

    public kp(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public /* synthetic */ kp(byte b, boolean z) {
        this.a = b;
    }

    public kp(np4 np4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = np4Var;
        this.b = i;
        this.d = str;
    }

    public kp(v07 v07Var, cz6 cz6Var, int i) {
        this.a = (byte) 8;
        this.d = v07Var;
        this.c = cz6Var;
        this.b = i;
    }
}
