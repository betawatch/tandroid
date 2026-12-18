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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class lq implements jk0, z05, jva {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public lq(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = em0.y;
                this.c = new mz5[i];
                this.d = new Bitmap[i];
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        r0 = new lu4(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
    
        r0 = new lu4(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r9.size() <= 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r0 = new lu4(r9, r7);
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
    
        return new lq(r12, (java.lang.Object) null, 0, (byte) 3);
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
    public static lq h(Resources resources, int i, Resources.Theme theme) {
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
                        ColorStateList b2 = kq2.b(resources, xml, asAttributeSet, theme);
                        return new lq(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = cof.d(resources, theme, asAttributeSet, th9.d);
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
                        TypedArray d2 = cof.d(resources, theme, asAttributeSet, th9.e);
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

    public static void k(Canvas canvas, rm rmVar, y14 y14Var, float f) {
        if (rmVar != null) {
            rmVar.setAlpha((int) (f * 255.0f));
            rmVar.draw(canvas);
        } else if (y14Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = y14Var.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), y14Var.f.w());
            y14Var.f.setAlpha(f);
            y14Var.f.g(canvas);
            canvas.restore();
        }
    }

    public final void A(int i, long j, i83 i83Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new gl(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new bh4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(i83Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        k57 k57Var = new k57(1, i, null, 3, null, ovc.n0(j), ovc.n0(j2));
        sb7 sb7Var = (sb7) this.c;
        sb7Var.getClass();
        i(new by2((Object) this, (Object) sb7Var, (Object) k57Var, (byte) 18));
    }

    public final void C(String str, lf4 lf4Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                tr7.i("cannot store more than MAX_VALUE elements");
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
        objArr[i5 + 1] = lf4Var;
        this.b = i4 + 1;
    }

    public final void a(int i, int i2) {
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        byte b = 0;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < em0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new am0(bitmap2, b));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            mz5[] mz5VarArr = (mz5[]) this.c;
            if (mz5VarArr[i4] == null) {
                mz5VarArr[i4] = new mz5((i2 * i) << 1);
            }
        }
    }

    public final void b() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            sw3.a(drawable);
            w84 w84Var = (w84) this.d;
            if (w84Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = gq.b;
                qt9.n(drawable, w84Var, drawableState);
            }
        }
    }

    @Override // jk0
    public final ik0 c(tf3 tf3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = tf3Var.d;
                long l = l(tf3Var);
                long m = tf3Var.m();
                tf3Var.a(Math.max(6, ((wr4) this.c).c), false);
                long l2 = l(tf3Var);
                return (l > j || l2 <= j) ? l2 <= j ? new ik0(l2, -2, tf3Var.m()) : new ik0(l, -1, j3) : new ik0(-9223372036854775807L, 0, m);
            default:
                long j4 = tf3Var.d;
                int min = (int) Math.min(112800L, tf3Var.c - j4);
                jd8 jd8Var = (jd8) this.d;
                jd8Var.K(min);
                tf3Var.l(jd8Var.a, 0, min, false);
                int i = jd8Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (jd8Var.a() >= 188) {
                        byte[] bArr = jd8Var.a;
                        int i2 = jd8Var.b;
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
                        int i3 = i2 + v18.R2;
                        if (i3 <= i) {
                            long a = ynf.a(jd8Var, i2, this.b);
                            if (a != j2) {
                                long b = ((pbc) this.c).b(a);
                                if (b > j) {
                                    return j7 == j2 ? new ik0(b, -1, j4) : new ik0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new ik0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            jd8Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j7 != j2 ? new ik0(j7, -2, j4 + j5) : ik0.d;
        }
    }

    public final mp9 d(boolean z) {
        xz5 xz5Var;
        xz5 xz5Var2;
        if (z && (xz5Var2 = (xz5) this.d) != null) {
            throw xz5Var2.a();
        }
        mp9 j = mp9.j(this.b, (Object[]) this.c, this);
        if (!z || (xz5Var = (xz5) this.d) == null) {
            return j;
        }
        throw xz5Var.a();
    }

    @Override // jk0
    public final void e() {
        switch (this.a) {
            case 5:
                break;
            default:
                jd8 jd8Var = (jd8) this.d;
                byte[] bArr = ovc.b;
                jd8Var.L(bArr.length, bArr);
                break;
        }
    }

    public yz5 f() {
        return d(false);
    }

    public final void i(kx2 kx2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            vb7 vb7Var = (vb7) it.next();
            ovc.c0(vb7Var.a, new ps6((Object) kx2Var, (Object) vb7Var.b, (byte) 27));
        }
    }

    public final void j(int i, ew4 ew4Var, int i2, Object obj, long j) {
        i(new mt6(this, new k57(1, i, ew4Var, i2, obj, ovc.n0(j), -9223372036854775807L), (byte) 9));
    }

    public final long l(tf3 tf3Var) {
        long j;
        boolean a;
        int c;
        long j2 = tf3Var.c;
        w31 w31Var = (w31) this.d;
        wr4 wr4Var = (wr4) this.c;
        while (true) {
            if (tf3Var.m() >= j2 - 6) {
                j = 6;
                break;
            }
            int i = this.b;
            long m = tf3Var.m();
            jd8 jd8Var = new jd8(17);
            tf3Var.l(jd8Var.a, 0, 2, false);
            if (jd8Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                tf3Var.f = 0;
                tf3Var.a((int) (m - tf3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = jd8Var.a;
                int i2 = 0;
                j = 6;
                while (i2 < 15 && (c = tf3Var.c(2 + i2, 15 - i2, bArr)) != -1) {
                    i2 += c;
                }
                jd8Var.M(i2 + 2);
                tf3Var.f = 0;
                tf3Var.a((int) (m - tf3Var.d), false);
                a = k8f.a(jd8Var, wr4Var, i, w31Var);
            }
            if (a) {
                break;
            }
            tf3Var.a(1, false);
        }
        if (tf3Var.m() < j2 - j) {
            return w31Var.a;
        }
        tf3Var.a((int) (j2 - tf3Var.m()), false);
        return wr4Var.j;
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
            if (obj instanceof opa) {
                opa opaVar = (opa) obj;
                boolean a = j36.a(opaVar.e(), svb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(opaVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != ewe.b) {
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

    @Override // z05
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        na7 na7Var = (na7) this.d;
        w97 w97Var = na7Var.j;
        v87 v87Var = (v87) this.c;
        int i = this.b;
        w97Var.getClass();
        w97 w97Var2 = na7Var.j;
        if (i == -1) {
            w97Var2.t();
            w97Var2.t.w0(list);
        } else {
            w97Var2.t();
            w97Var2.t.Z(i, list);
        }
        mv8 mv8Var = new mv8();
        mv8Var.a.b(20);
        mv8Var.b();
        w97Var2.n(v87Var);
    }

    public final void p(im6 im6Var, int i, int i2, ew4 ew4Var, int i3, Object obj, long j, long j2) {
        i(new ub7(this, im6Var, new k57(i, i2, ew4Var, i3, obj, ovc.n0(j), ovc.n0(j2)), (byte) 1));
    }

    public final void q(im6 im6Var, int i) {
        r(im6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void r(im6 im6Var, int i, int i2, ew4 ew4Var, int i3, Object obj, long j, long j2) {
        i(new ub7(this, im6Var, new k57(i, i2, ew4Var, i3, obj, ovc.n0(j), ovc.n0(j2)), (byte) 0));
    }

    @Override // jva
    public final boolean r0() {
        pz7 pz7Var = (pz7) this.d;
        pz7Var.P1(pz7Var.N0(this.b, (ug7) this.c, "forward", "copy_link"));
        return false;
    }

    public final void s(im6 im6Var, int i, int i2, ew4 ew4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        i(new ng(this, im6Var, new k57(i, i2, ew4Var, i3, obj, ovc.n0(j), ovc.n0(j2)), iOException, z));
    }

    public final void t(im6 im6Var, int i, IOException iOException, boolean z) {
        s(im6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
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
        int[] iArr = wh9.f;
        e29 T = e29.T(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) T.c;
        c2d.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) T.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = tce.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                sw3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(T.D(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(sw3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            T.X();
        }
    }

    public final void v(im6 im6Var, int i, int i2, ew4 ew4Var, int i3, Object obj, long j, long j2, int i4) {
        i(new bo((Object) this, (Object) im6Var, (Object) new k57(i, i2, ew4Var, i3, obj, ovc.n0(j), ovc.n0(j2)), i4, (byte) 5));
    }

    public lq x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, oz5.b(objArr.length, i));
        }
        sje.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public lq y(Set set) {
        if (wz8.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, oz5.b(objArr.length, size));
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
        A(i, 200L, i83.f);
    }

    private final void w() {
    }

    @Override // jva
    public final void L() {
    }

    @Override // z05
    public final void g(Throwable th) {
    }

    public lq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 20;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ lq(bn9 bn9Var, byte b) {
        this.a = b;
        this.d = bn9Var;
    }

    public /* synthetic */ lq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ lq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public lq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public lq(xt9 xt9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = xt9Var;
        this.b = -1;
    }

    public lq(wr4 wr4Var, int i) {
        this.a = (byte) 5;
        this.c = wr4Var;
        this.b = i;
        this.d = new w31();
    }

    public lq(int i, pbc pbcVar) {
        this.a = (byte) 18;
        this.b = i;
        this.c = pbcVar;
        this.d = new jd8();
    }

    public lq(int i, hpb hpbVar, re3 re3Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = hpbVar;
        this.d = re3Var;
    }

    public lq(int i) {
        this.a = (byte) 6;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public /* synthetic */ lq(byte b, boolean z) {
        this.a = b;
    }

    public lq(ew4 ew4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = ew4Var;
        this.b = i;
        this.d = str;
    }

    public lq(na7 na7Var, v87 v87Var, int i) {
        this.a = (byte) 9;
        this.d = na7Var;
        this.c = v87Var;
        this.b = i;
    }
}
