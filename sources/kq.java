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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class kq implements xj0, cx4, jpa {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public kq(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = nl0.y;
                this.c = new cv5[i];
                this.d = new Bitmap[i];
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        r0 = new xq4(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
    
        r0 = new xq4(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r9.size() <= 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r0 = new xq4(r9, r7);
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
    
        return new kq(r12, (java.lang.Object) null, 0, (byte) 3);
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
    public static kq f(Resources resources, int i, Resources.Theme theme) {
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
                        ColorStateList b2 = ep2.b(resources, xml, asAttributeSet, theme);
                        return new kq(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = lgf.d(resources, theme, asAttributeSet, tc9.d);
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
                        TypedArray d2 = lgf.d(resources, theme, asAttributeSet, tc9.e);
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

    public static void j(Canvas canvas, qm qmVar, ez3 ez3Var, float f) {
        if (qmVar != null) {
            qmVar.setAlpha((int) (f * 255.0f));
            qmVar.draw(canvas);
        } else if (ez3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = ez3Var.f;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.v(), ez3Var.f.w());
            ez3Var.f.setAlpha(f);
            ez3Var.f.g(canvas);
            canvas.restore();
        }
    }

    public final void A(int i, long j, a73 a73Var) {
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
        ((ValueAnimator) this.c).addListener(new ld4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(a73Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        t07 t07Var = new t07(1, i, null, 3, null, spc.i0(j), spc.i0(j2));
        f77 f77Var = (f77) this.c;
        f77Var.getClass();
        g(new tw2((Object) this, (Object) f77Var, (Object) t07Var, (byte) 18));
    }

    public final void C(String str, vb4 vb4Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                o67.b("cannot store more than MAX_VALUE elements");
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
        objArr[i5 + 1] = vb4Var;
        this.b = i4 + 1;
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
                    Utilities.e.b(new vz(bitmap2, (byte) 11));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            cv5[] cv5VarArr = (cv5[]) this.c;
            if (cv5VarArr[i4] == null) {
                cv5VarArr[i4] = new cv5((i2 * i) << 1);
            }
        }
    }

    @Override // xj0
    public final wj0 b(sd3 sd3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = sd3Var.d;
                long k = k(sd3Var);
                long e = sd3Var.e();
                sd3Var.a(Math.max(6, ((bo4) this.c).c), false);
                long k2 = k(sd3Var);
                return (k > j || k2 <= j) ? k2 <= j ? new wj0(k2, -2, sd3Var.e()) : new wj0(k, -1, j3) : new wj0(-9223372036854775807L, 0, e);
            default:
                long j4 = sd3Var.d;
                int min = (int) Math.min(112800L, sd3Var.c - j4);
                m88 m88Var = (m88) this.d;
                m88Var.K(min);
                sd3Var.d(m88Var.a, 0, min, false);
                int i = m88Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (m88Var.a() >= 188) {
                        byte[] bArr = m88Var.a;
                        int i2 = m88Var.b;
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
                        int i3 = i2 + xw7.R2;
                        if (i3 <= i) {
                            long a = fgf.a(m88Var, i2, this.b);
                            if (a != j2) {
                                long b = ((w5c) this.c).b(a);
                                if (b > j) {
                                    return j7 == j2 ? new wj0(b, -1, j4) : new wj0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new wj0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            m88Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j7 != j2 ? new wj0(j7, -2, j4 + j5) : wj0.d;
        }
    }

    public final void c() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            fu3.a(drawable);
            b64 b64Var = (b64) this.d;
            if (b64Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = fq.b;
                po9.n(drawable, b64Var, drawableState);
            }
        }
    }

    public final lk9 d(boolean z) {
        ov5 ov5Var;
        ov5 ov5Var2;
        if (z && (ov5Var2 = (ov5) this.d) != null) {
            throw ov5Var2.a();
        }
        lk9 g = lk9.g(this.b, (Object[]) this.c, this);
        if (!z || (ov5Var = (ov5) this.d) == null) {
            return g;
        }
        throw ov5Var.a();
    }

    public pv5 e() {
        return d(false);
    }

    public final void g(cw2 cw2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            i77 i77Var = (i77) it.next();
            spc.X(i77Var.a, new xo6((Object) cw2Var, (Object) i77Var.b, (byte) 20));
        }
    }

    @Override // xj0
    public final void h() {
        switch (this.a) {
            case 5:
                break;
            default:
                m88 m88Var = (m88) this.d;
                byte[] bArr = spc.b;
                m88Var.L(bArr.length, bArr);
                break;
        }
    }

    public final void i(int i, is4 is4Var, int i2, Object obj, long j) {
        g(new yo6(this, new t07(1, i, is4Var, i2, obj, spc.i0(j), -9223372036854775807L), (byte) 9));
    }

    public final long k(sd3 sd3Var) {
        long j;
        boolean a;
        int h;
        long j2 = sd3Var.c;
        b31 b31Var = (b31) this.d;
        bo4 bo4Var = (bo4) this.c;
        while (true) {
            if (sd3Var.e() >= j2 - 6) {
                j = 6;
                break;
            }
            int i = this.b;
            long e = sd3Var.e();
            m88 m88Var = new m88(17);
            sd3Var.d(m88Var.a, 0, 2, false);
            if (m88Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                sd3Var.f = 0;
                sd3Var.a((int) (e - sd3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = m88Var.a;
                int i2 = 0;
                j = 6;
                while (i2 < 15 && (h = sd3Var.h(2 + i2, 15 - i2, bArr)) != -1) {
                    i2 += h;
                }
                m88Var.M(i2 + 2);
                sd3Var.f = 0;
                sd3Var.a((int) (e - sd3Var.d), false);
                a = yze.a(m88Var, bo4Var, i, b31Var);
            }
            if (a) {
                break;
            }
            sd3Var.a(1, false);
        }
        if (sd3Var.e() < j2 - j) {
            return b31Var.a;
        }
        sd3Var.a((int) (j2 - sd3Var.e()), false);
        return bo4Var.j;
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

    public final String n() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.c)[i2];
            if (obj instanceof nja) {
                nja njaVar = (nja) obj;
                boolean a = ry5.a(njaVar.e(), zpb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(njaVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != mo7.c) {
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

    @Override // cx4
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        z57 z57Var = (z57) this.d;
        i57 i57Var = z57Var.j;
        g47 g47Var = (g47) this.c;
        int i = this.b;
        i57Var.getClass();
        i57 i57Var2 = z57Var.j;
        if (i == -1) {
            i57Var2.t();
            i57Var2.t.w0(list);
        } else {
            i57Var2.t();
            i57Var2.t.Z(i, list);
        }
        lq8 lq8Var = new lq8();
        lq8Var.a.b(20);
        lq8Var.b();
        i57Var2.n(g47Var);
    }

    public final void p(qh6 qh6Var, int i, int i2, is4 is4Var, int i3, Object obj, long j, long j2) {
        g(new h77(this, qh6Var, new t07(i, i2, is4Var, i3, obj, spc.i0(j), spc.i0(j2)), (byte) 1));
    }

    public final void q(qh6 qh6Var, int i) {
        r(qh6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void r(qh6 qh6Var, int i, int i2, is4 is4Var, int i3, Object obj, long j, long j2) {
        g(new h77(this, qh6Var, new t07(i, i2, is4Var, i3, obj, spc.i0(j), spc.i0(j2)), (byte) 0));
    }

    public final void s(qh6 qh6Var, int i, int i2, is4 is4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        g(new mg(this, qh6Var, new t07(i, i2, is4Var, i3, obj, spc.i0(j), spc.i0(j2)), iOException, z));
    }

    public final void t(qh6 qh6Var, int i, IOException iOException, boolean z) {
        s(qh6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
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
        int[] iArr = wc9.f;
        on9 G = on9.G(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) G.c;
        cvc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) G.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = q5e.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                fu3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(G.s(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(fu3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            G.M();
        }
    }

    public final void v(qh6 qh6Var, int i, int i2, is4 is4Var, int i3, Object obj, long j, long j2, int i4) {
        g(new ao((Object) this, (Object) qh6Var, (Object) new t07(i, i2, is4Var, i3, obj, spc.i0(j), spc.i0(j2)), i4, (byte) 5));
    }

    public kq x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, ev5.b(objArr.length, i));
        }
        uae.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public kq y(Set set) {
        if (vu8.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, ev5.b(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            x(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // jpa
    public final boolean y0() {
        su7 su7Var = (su7) this.d;
        su7Var.H1(su7Var.F0(this.b, (fc7) this.c, "forward", "copy_link"));
        return false;
    }

    public final void z(int i) {
        A(i, 200L, a73.f);
    }

    private final void w() {
    }

    @Override // jpa
    public final void Q() {
    }

    @Override // cx4
    public final void m(Throwable th) {
    }

    public kq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 20;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ kq(bi9 bi9Var, byte b) {
        this.a = b;
        this.d = bi9Var;
    }

    public /* synthetic */ kq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ kq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public kq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public kq(d0a d0aVar) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = d0aVar;
        this.b = -1;
    }

    public kq(bo4 bo4Var, int i) {
        this.a = (byte) 5;
        this.c = bo4Var;
        this.b = i;
        this.d = new b31();
    }

    public kq(int i, w5c w5cVar) {
        this.a = (byte) 18;
        this.b = i;
        this.c = w5cVar;
        this.d = new m88();
    }

    public kq(int i, pjb pjbVar, ue3 ue3Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = pjbVar;
        this.d = ue3Var;
    }

    public kq(int i) {
        this.a = (byte) 6;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public /* synthetic */ kq(byte b, boolean z) {
        this.a = b;
    }

    public kq(is4 is4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = is4Var;
        this.b = i;
        this.d = str;
    }

    public kq(z57 z57Var, g47 g47Var, int i) {
        this.a = (byte) 9;
        this.d = z57Var;
        this.c = g47Var;
        this.b = i;
    }
}
