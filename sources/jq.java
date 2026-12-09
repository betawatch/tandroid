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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class jq implements xj0, hw4, cma {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public jq(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = nl0.y;
                this.c = new tt5[i];
                this.d = new Bitmap[i];
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        r0 = new kt4(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
    
        r0 = new kt4(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r9.size() <= 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r0 = new kt4(r9, r7);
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
    
        return new jq(r12, (java.lang.Object) null, 0, (byte) 3);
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
    public static jq g(Resources resources, int i, Resources.Theme theme) {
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
                        ColorStateList b2 = uo2.b(resources, xml, asAttributeSet, theme);
                        return new jq(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = ibf.d(resources, theme, asAttributeSet, aa9.d);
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
                        TypedArray d2 = ibf.d(resources, theme, asAttributeSet, aa9.e);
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

    public final void A(int i, long j, t63 t63Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new fl(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new yc4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(t63Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        cz6 cz6Var = new cz6(1, i, null, 3, null, wkc.i0(j), wkc.i0(j2));
        n57 n57Var = (n57) this.c;
        n57Var.getClass();
        h(new lw2((Object) this, (Object) n57Var, (Object) cz6Var, (byte) 18));
    }

    public final void C(String str, ib4 ib4Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                w47.b("cannot store more than MAX_VALUE elements");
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
        objArr[i5 + 1] = ib4Var;
        this.b = i4 + 1;
    }

    @Override // cma
    public final boolean F() {
        zs7 zs7Var = (zs7) this.d;
        zs7Var.H1(zs7Var.F0(this.b, (pa7) this.c, "forward", "copy_link"));
        return false;
    }

    public final void a(int i, int i2) {
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < nl0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new bz(bitmap2, (byte) 12));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            tt5[] tt5VarArr = (tt5[]) this.c;
            if (tt5VarArr[i4] == null) {
                tt5VarArr[i4] = new tt5((i2 * i) << 1);
            }
        }
    }

    @Override // xj0
    public final wj0 b(md3 md3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = md3Var.d;
                long j4 = j(md3Var);
                long f = md3Var.f();
                md3Var.a(Math.max(6, ((on4) this.c).c), false);
                long j5 = j(md3Var);
                return (j4 > j || j5 <= j) ? j5 <= j ? new wj0(j5, -2, md3Var.f()) : new wj0(j4, -1, j3) : new wj0(-9223372036854775807L, 0, f);
            default:
                long j6 = md3Var.d;
                int min = (int) Math.min(112800L, md3Var.c - j6);
                z58 z58Var = (z58) this.d;
                z58Var.K(min);
                md3Var.d(z58Var.a, 0, min, false);
                int i = z58Var.c;
                long j7 = -1;
                long j8 = -1;
                long j9 = -9223372036854775807L;
                while (true) {
                    if (z58Var.a() >= 188) {
                        byte[] bArr = z58Var.a;
                        int i2 = z58Var.b;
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
                        int i3 = i2 + dv7.R2;
                        if (i3 <= i) {
                            long a = cbf.a(z58Var, i2, this.b);
                            if (a != j2) {
                                long b = ((i1c) this.c).b(a);
                                if (b > j) {
                                    return j9 == j2 ? new wj0(b, -1, j6) : new wj0(-9223372036854775807L, 0, j6 + j8);
                                }
                                j9 = b;
                                if (100000 + j9 > j) {
                                    return new wj0(-9223372036854775807L, 0, j6 + i2);
                                }
                                j8 = i2;
                            }
                            z58Var.N(i3);
                            j7 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j9 != j2 ? new wj0(j9, -2, j6 + j7) : wj0.d;
        }
    }

    @Override // xj0
    public final void c() {
        switch (this.a) {
            case 4:
                break;
            default:
                z58 z58Var = (z58) this.d;
                byte[] bArr = wkc.b;
                z58Var.L(bArr.length, bArr);
                break;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            nt3.a(drawable);
            o54 o54Var = (o54) this.d;
            if (o54Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = eq.b;
                rl9.n(drawable, o54Var, drawableState);
            }
        }
    }

    public final rh9 e(boolean z) {
        fu5 fu5Var;
        fu5 fu5Var2;
        if (z && (fu5Var2 = (fu5) this.d) != null) {
            throw fu5Var2.a();
        }
        rh9 g = rh9.g(this.b, (Object[]) this.c, this);
        if (!z || (fu5Var = (fu5) this.d) == null) {
            return g;
        }
        throw fu5Var.a();
    }

    public gu5 f() {
        return e(false);
    }

    public final void h(uv2 uv2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            q57 q57Var = (q57) it.next();
            wkc.X(q57Var.a, new qn6((Object) uv2Var, (Object) q57Var.b, (byte) 19));
        }
    }

    public final void i(int i, ur4 ur4Var, int i2, Object obj, long j) {
        h(new ns6(this, new cz6(1, i, ur4Var, i2, obj, wkc.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long j(md3 md3Var) {
        long j;
        boolean a;
        int h;
        long j2 = md3Var.c;
        e31 e31Var = (e31) this.d;
        on4 on4Var = (on4) this.c;
        while (true) {
            if (md3Var.f() >= j2 - 6) {
                j = 6;
                break;
            }
            int i = this.b;
            long f = md3Var.f();
            z58 z58Var = new z58(17);
            md3Var.d(z58Var.a, 0, 2, false);
            if (z58Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                md3Var.f = 0;
                md3Var.a((int) (f - md3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = z58Var.a;
                int i2 = 0;
                j = 6;
                while (i2 < 15 && (h = md3Var.h(2 + i2, 15 - i2, bArr)) != -1) {
                    i2 += h;
                }
                z58Var.M(i2 + 2);
                md3Var.f = 0;
                md3Var.a((int) (f - md3Var.d), false);
                a = xue.a(z58Var, on4Var, i, e31Var);
            }
            if (a) {
                break;
            }
            md3Var.a(1, false);
        }
        if (md3Var.f() < j2 - j) {
            return e31Var.a;
        }
        md3Var.a((int) (j2 - md3Var.f()), false);
        return on4Var.j;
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
            if (obj instanceof oga) {
                oga ogaVar = (oga) obj;
                boolean a = hx5.a(ogaVar.e(), hmb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(ogaVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != um7.c) {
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

    public final void o(eg6 eg6Var, int i, int i2, ur4 ur4Var, int i3, Object obj, long j, long j2) {
        h(new p57(this, eg6Var, new cz6(i, i2, ur4Var, i3, obj, wkc.i0(j), wkc.i0(j2)), (byte) 1));
    }

    @Override // hw4
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        i47 i47Var = (i47) this.d;
        q37 q37Var = i47Var.j;
        p27 p27Var = (p27) this.c;
        int i = this.b;
        q37Var.getClass();
        q37 q37Var2 = i47Var.j;
        if (i == -1) {
            q37Var2.t();
            q37Var2.t.w0(list);
        } else {
            q37Var2.t();
            q37Var2.t.Z(i, list);
        }
        zn8 zn8Var = new zn8();
        zn8Var.a.b(20);
        zn8Var.b();
        q37Var2.n(p27Var);
    }

    public final void p(eg6 eg6Var, int i) {
        q(eg6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(eg6 eg6Var, int i, int i2, ur4 ur4Var, int i3, Object obj, long j, long j2) {
        h(new p57(this, eg6Var, new cz6(i, i2, ur4Var, i3, obj, wkc.i0(j), wkc.i0(j2)), (byte) 0));
    }

    public final void r(eg6 eg6Var, int i, int i2, ur4 ur4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new mg(this, eg6Var, new cz6(i, i2, ur4Var, i3, obj, wkc.i0(j), wkc.i0(j2)), iOException, z));
    }

    public final void t(eg6 eg6Var, int i, IOException iOException, boolean z) {
        r(eg6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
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
        int[] iArr = da9.f;
        kv9 v = kv9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        aqc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = i0e.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                nt3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.l(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(nt3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            v.y();
        }
    }

    public final void v(eg6 eg6Var, int i, int i2, ur4 ur4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new zn((Object) this, (Object) eg6Var, (Object) new cz6(i, i2, ur4Var, i3, obj, wkc.i0(j), wkc.i0(j2)), i4, (byte) 5));
    }

    public jq x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, vt5.b(objArr.length, i));
        }
        s5e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public jq y(Set set) {
        if (js8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, vt5.b(objArr.length, size));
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
        A(i, 200L, t63.f);
    }

    private final void w() {
    }

    @Override // cma
    public final void s() {
    }

    @Override // hw4
    public final void k(Throwable th) {
    }

    public jq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 18;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ jq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ jq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public jq(hf9 hf9Var) {
        this.a = (byte) 12;
        this.d = hf9Var;
    }

    public jq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public jq(gx9 gx9Var) {
        this.a = (byte) 14;
        this.c = new SparseArray();
        this.d = gx9Var;
        this.b = -1;
    }

    public jq(on4 on4Var, int i) {
        this.a = (byte) 4;
        this.c = on4Var;
        this.b = i;
        this.d = new e31();
    }

    public jq(int i, i1c i1cVar) {
        this.a = (byte) 16;
        this.b = i;
        this.c = i1cVar;
        this.d = new z58();
    }

    public jq(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public /* synthetic */ jq(byte b, boolean z) {
        this.a = b;
    }

    public jq(ur4 ur4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = ur4Var;
        this.b = i;
        this.d = str;
    }

    public jq(i47 i47Var, p27 p27Var, int i) {
        this.a = (byte) 8;
        this.d = i47Var;
        this.c = p27Var;
        this.b = i;
    }
}
