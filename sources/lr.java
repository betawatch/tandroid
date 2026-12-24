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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class lr implements jl0, e25, zwa {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public lr(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = fn0.y;
                this.c = new t06[i];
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
    
        return new lr(r12, (java.lang.Object) null, 0, (byte) 3);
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
    public static lr h(Resources resources, int i, Resources.Theme theme) {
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
                        ColorStateList b2 = nr2.b(resources, xml, asAttributeSet, theme);
                        return new lr(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = pqf.d(resources, theme, asAttributeSet, nj9.d);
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
                        TypedArray d2 = pqf.d(resources, theme, asAttributeSet, nj9.e);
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

    public static void k(Canvas canvas, rn rnVar, g34 g34Var, float f) {
        if (rnVar != null) {
            rnVar.setAlpha((int) (f * 255.0f));
            rnVar.draw(canvas);
        } else if (g34Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = g34Var.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), g34Var.f.w());
            g34Var.f.setAlpha(f);
            g34Var.f.g(canvas);
            canvas.restore();
        }
    }

    public final void A(int i, long j, m93 m93Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new gm(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new fi4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(m93Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        w67 w67Var = new w67(1, i, null, 3, null, ayc.n0(j), ayc.n0(j2));
        fd7 fd7Var = (fd7) this.c;
        fd7Var.getClass();
        i(new ez2((Object) this, (Object) fd7Var, (Object) w67Var, (byte) 18));
    }

    public final void C(String str, pg4 pg4Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                ft7.h("cannot store more than MAX_VALUE elements");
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
        objArr[i5 + 1] = pg4Var;
        this.b = i4 + 1;
    }

    public final void a(int i, int i2) {
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        byte b = 0;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < fn0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new bn0(bitmap2, b));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            t06[] t06VarArr = (t06[]) this.c;
            if (t06VarArr[i4] == null) {
                t06VarArr[i4] = new t06((i2 * i) << 1);
            }
        }
    }

    @Override // jl0
    public final il0 b(xg3 xg3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = xg3Var.d;
                long l = l(xg3Var);
                long m = xg3Var.m();
                xg3Var.a(Math.max(6, ((dt4) this.c).c), false);
                long l2 = l(xg3Var);
                return (l > j || l2 <= j) ? l2 <= j ? new il0(l2, -2, xg3Var.m()) : new il0(l, -1, j3) : new il0(-9223372036854775807L, 0, m);
            default:
                long j4 = xg3Var.d;
                int min = (int) Math.min(112800L, xg3Var.c - j4);
                ye8 ye8Var = (ye8) this.d;
                ye8Var.K(min);
                xg3Var.h(ye8Var.a, 0, min, false);
                int i = ye8Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (ye8Var.a() >= 188) {
                        byte[] bArr = ye8Var.a;
                        int i2 = ye8Var.b;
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
                        int i3 = i2 + j38.R2;
                        if (i3 <= i) {
                            long a = lqf.a(ye8Var, i2, this.b);
                            if (a != j2) {
                                long b = ((udc) this.c).b(a);
                                if (b > j) {
                                    return j7 == j2 ? new il0(b, -1, j4) : new il0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new il0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            ye8Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j7 != j2 ? new il0(j7, -2, j4 + j5) : il0.d;
        }
    }

    @Override // jl0
    public final void c() {
        switch (this.a) {
            case 5:
                break;
            default:
                ye8 ye8Var = (ye8) this.d;
                byte[] bArr = ayc.b;
                ye8Var.L(bArr.length, bArr);
                break;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            zx3.a(drawable);
            da4 da4Var = (da4) this.d;
            if (da4Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = gr.b;
                hv9.n(drawable, da4Var, drawableState);
            }
        }
    }

    public final er9 e(boolean z) {
        e16 e16Var;
        e16 e16Var2;
        if (z && (e16Var2 = (e16) this.d) != null) {
            throw e16Var2.a();
        }
        er9 j = er9.j(this.b, (Object[]) this.c, this);
        if (!z || (e16Var = (e16) this.d) == null) {
            return j;
        }
        throw e16Var.a();
    }

    public f16 f() {
        return e(false);
    }

    public final void i(ny2 ny2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            id7 id7Var = (id7) it.next();
            ayc.c0(id7Var.a, new kt6((Object) ny2Var, (Object) id7Var.b, (byte) 29));
        }
    }

    public final void j(int i, ix4 ix4Var, int i2, Object obj, long j) {
        i(new wu6(this, new w67(1, i, ix4Var, i2, obj, ayc.n0(j), -9223372036854775807L), (byte) 10));
    }

    public final long l(xg3 xg3Var) {
        long j;
        boolean a;
        int c;
        long j2 = xg3Var.c;
        w41 w41Var = (w41) this.d;
        dt4 dt4Var = (dt4) this.c;
        while (true) {
            if (xg3Var.m() >= j2 - 6) {
                j = 6;
                break;
            }
            int i = this.b;
            long m = xg3Var.m();
            ye8 ye8Var = new ye8(17);
            xg3Var.h(ye8Var.a, 0, 2, false);
            if (ye8Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                xg3Var.f = 0;
                xg3Var.a((int) (m - xg3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = ye8Var.a;
                int i2 = 0;
                j = 6;
                while (i2 < 15 && (c = xg3Var.c(2 + i2, 15 - i2, bArr)) != -1) {
                    i2 += c;
                }
                ye8Var.M(i2 + 2);
                xg3Var.f = 0;
                xg3Var.a((int) (m - xg3Var.d), false);
                a = xaf.a(ye8Var, dt4Var, i, w41Var);
            }
            if (a) {
                break;
            }
            xg3Var.a(1, false);
        }
        if (xg3Var.m() < j2 - j) {
            return w41Var.a;
        }
        xg3Var.a((int) (j2 - xg3Var.m()), false);
        return dt4Var.j;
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
            if (obj instanceof fra) {
                fra fraVar = (fra) obj;
                boolean a = q46.a(fraVar.e(), txb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(fraVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != sye.b) {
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

    @Override // e25
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        ac7 ac7Var = (ac7) this.d;
        ib7 ib7Var = ac7Var.j;
        ha7 ha7Var = (ha7) this.c;
        int i = this.b;
        ib7Var.getClass();
        ib7 ib7Var2 = ac7Var.j;
        if (i == -1) {
            ib7Var2.t();
            ib7Var2.t.w0(list);
        } else {
            ib7Var2.t();
            ib7Var2.t.Z(i, list);
        }
        zw8 zw8Var = new zw8();
        zw8Var.a.b(20);
        zw8Var.b();
        ib7Var2.n(ha7Var);
    }

    public final void p(rn6 rn6Var, int i, int i2, ix4 ix4Var, int i3, Object obj, long j, long j2) {
        i(new hd7(this, rn6Var, new w67(i, i2, ix4Var, i3, obj, ayc.n0(j), ayc.n0(j2)), (byte) 1));
    }

    public final void q(rn6 rn6Var, int i) {
        r(rn6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // zwa
    public final boolean q0() {
        c18 c18Var = (c18) this.d;
        c18Var.O1(c18Var.M0(this.b, (fi7) this.c, "forward", "copy_link"));
        return false;
    }

    public final void r(rn6 rn6Var, int i, int i2, ix4 ix4Var, int i3, Object obj, long j, long j2) {
        i(new hd7(this, rn6Var, new w67(i, i2, ix4Var, i3, obj, ayc.n0(j), ayc.n0(j2)), (byte) 0));
    }

    public final void s(rn6 rn6Var, int i, int i2, ix4 ix4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        i(new nh(this, rn6Var, new w67(i, i2, ix4Var, i3, obj, ayc.n0(j), ayc.n0(j2)), iOException, z));
    }

    public final void t(rn6 rn6Var, int i, IOException iOException, boolean z) {
        s(rn6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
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
        int[] iArr = qj9.f;
        xh8 R = xh8.R(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) R.c;
        m4d.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) R.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = kfe.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                zx3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(R.D(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(zx3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            R.X();
        }
    }

    public final void v(rn6 rn6Var, int i, int i2, ix4 ix4Var, int i3, Object obj, long j, long j2, int i4) {
        i(new cp((Object) this, (Object) rn6Var, (Object) new w67(i, i2, ix4Var, i3, obj, ayc.n0(j), ayc.n0(j2)), i4, (byte) 5));
    }

    public lr x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, v06.b(objArr.length, i));
        }
        ime.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public lr y(Set set) {
        if (j19.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, v06.b(objArr.length, size));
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
        A(i, 200L, m93.f);
    }

    private final void w() {
    }

    @Override // zwa
    public final void J() {
    }

    @Override // e25
    public final void g(Throwable th) {
    }

    public lr(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 20;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ lr(uo9 uo9Var, byte b) {
        this.a = b;
        this.d = uo9Var;
    }

    public /* synthetic */ lr(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ lr(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public lr(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public lr(ov9 ov9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = ov9Var;
        this.b = -1;
    }

    public lr(dt4 dt4Var, int i) {
        this.a = (byte) 5;
        this.c = dt4Var;
        this.b = i;
        this.d = new w41();
    }

    public lr(int i, udc udcVar) {
        this.a = (byte) 18;
        this.b = i;
        this.c = udcVar;
        this.d = new ye8();
    }

    public lr(int i, jrb jrbVar, b73 b73Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = jrbVar;
        this.d = b73Var;
    }

    public lr(int i) {
        this.a = (byte) 6;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public /* synthetic */ lr(byte b, boolean z) {
        this.a = b;
    }

    public lr(ix4 ix4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = ix4Var;
        this.b = i;
        this.d = str;
    }

    public lr(ac7 ac7Var, ha7 ha7Var, int i) {
        this.a = (byte) 9;
        this.d = ac7Var;
        this.c = ha7Var;
        this.b = i;
    }
}
