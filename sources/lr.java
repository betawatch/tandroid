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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class lr implements jl0, c25, zva {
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
                int i = en0.y;
                this.c = new p06[i];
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
                        ColorStateList b2 = lr2.b(resources, xml, asAttributeSet, theme);
                        return new lr(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = ipf.d(resources, theme, asAttributeSet, ni9.d);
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
                        TypedArray d2 = ipf.d(resources, theme, asAttributeSet, ni9.e);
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

    public static void k(Canvas canvas, rn rnVar, e34 e34Var, float f) {
        if (rnVar != null) {
            rnVar.setAlpha((int) (f * 255.0f));
            rnVar.draw(canvas);
        } else if (e34Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = e34Var.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), e34Var.f.w());
            e34Var.f.setAlpha(f);
            e34Var.f.g(canvas);
            canvas.restore();
        }
    }

    public final void A(int i, long j, k93 k93Var) {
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
        ((ValueAnimator) this.c).addListener(new di4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(k93Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        h67 h67Var = new h67(1, i, null, 3, null, swc.n0(j), swc.n0(j2));
        qc7 qc7Var = (qc7) this.c;
        qc7Var.getClass();
        i(new cz2((Object) this, (Object) qc7Var, (Object) h67Var, (byte) 18));
    }

    public final void C(String str, ng4 ng4Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                rs7.h("cannot store more than MAX_VALUE elements");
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
        objArr[i5 + 1] = ng4Var;
        this.b = i4 + 1;
    }

    public final void a(int i, int i2) {
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        byte b = 0;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < en0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new an0(bitmap2, b));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            p06[] p06VarArr = (p06[]) this.c;
            if (p06VarArr[i4] == null) {
                p06VarArr[i4] = new p06((i2 * i) << 1);
            }
        }
    }

    @Override // jl0
    public final il0 b(vg3 vg3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = vg3Var.d;
                long l = l(vg3Var);
                long m = vg3Var.m();
                vg3Var.a(Math.max(6, ((bt4) this.c).c), false);
                long l2 = l(vg3Var);
                return (l > j || l2 <= j) ? l2 <= j ? new il0(l2, -2, vg3Var.m()) : new il0(l, -1, j3) : new il0(-9223372036854775807L, 0, m);
            default:
                long j4 = vg3Var.d;
                int min = (int) Math.min(112800L, vg3Var.c - j4);
                yd8 yd8Var = (yd8) this.d;
                yd8Var.K(min);
                vg3Var.h(yd8Var.a, 0, min, false);
                int i = yd8Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (yd8Var.a() >= 188) {
                        byte[] bArr = yd8Var.a;
                        int i2 = yd8Var.b;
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
                        int i3 = i2 + v28.R2;
                        if (i3 <= i) {
                            long a = fpf.a(yd8Var, i2, this.b);
                            if (a != j2) {
                                long b = ((kcc) this.c).b(a);
                                if (b > j) {
                                    return j7 == j2 ? new il0(b, -1, j4) : new il0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new il0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            yd8Var.N(i3);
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
                yd8 yd8Var = (yd8) this.d;
                byte[] bArr = swc.b;
                yd8Var.L(bArr.length, bArr);
                break;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            xx3.a(drawable);
            ba4 ba4Var = (ba4) this.d;
            if (ba4Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = gr.b;
                hu9.n(drawable, ba4Var, drawableState);
            }
        }
    }

    public final eq9 e(boolean z) {
        a16 a16Var;
        a16 a16Var2;
        if (z && (a16Var2 = (a16) this.d) != null) {
            throw a16Var2.a();
        }
        eq9 j = eq9.j(this.b, (Object[]) this.c, this);
        if (!z || (a16Var = (a16) this.d) == null) {
            return j;
        }
        throw a16Var.a();
    }

    public b16 f() {
        return e(false);
    }

    public final void i(ly2 ly2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            tc7 tc7Var = (tc7) it.next();
            swc.c0(tc7Var.a, new ht6((Object) ly2Var, (Object) tc7Var.b, (byte) 28));
        }
    }

    public final void j(int i, gx4 gx4Var, int i2, Object obj, long j) {
        i(new tu6(this, new h67(1, i, gx4Var, i2, obj, swc.n0(j), -9223372036854775807L), (byte) 10));
    }

    public final long l(vg3 vg3Var) {
        long j;
        boolean a;
        int c;
        long j2 = vg3Var.c;
        u41 u41Var = (u41) this.d;
        bt4 bt4Var = (bt4) this.c;
        while (true) {
            if (vg3Var.m() >= j2 - 6) {
                j = 6;
                break;
            }
            int i = this.b;
            long m = vg3Var.m();
            yd8 yd8Var = new yd8(17);
            vg3Var.h(yd8Var.a, 0, 2, false);
            if (yd8Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                vg3Var.f = 0;
                vg3Var.a((int) (m - vg3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = yd8Var.a;
                int i2 = 0;
                j = 6;
                while (i2 < 15 && (c = vg3Var.c(2 + i2, 15 - i2, bArr)) != -1) {
                    i2 += c;
                }
                yd8Var.M(i2 + 2);
                vg3Var.f = 0;
                vg3Var.a((int) (m - vg3Var.d), false);
                a = t9f.a(yd8Var, bt4Var, i, u41Var);
            }
            if (a) {
                break;
            }
            vg3Var.a(1, false);
        }
        if (vg3Var.m() < j2 - j) {
            return u41Var.a;
        }
        vg3Var.a((int) (j2 - vg3Var.m()), false);
        return bt4Var.j;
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
            if (obj instanceof fqa) {
                fqa fqaVar = (fqa) obj;
                boolean a = n46.a(fqaVar.e(), vwb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(fqaVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != jxe.b) {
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

    @Override // c25
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        lb7 lb7Var = (lb7) this.d;
        ta7 ta7Var = lb7Var.j;
        s97 s97Var = (s97) this.c;
        int i = this.b;
        ta7Var.getClass();
        ta7 ta7Var2 = lb7Var.j;
        if (i == -1) {
            ta7Var2.t();
            ta7Var2.t.w0(list);
        } else {
            ta7Var2.t();
            ta7Var2.t.Z(i, list);
        }
        zv8 zv8Var = new zv8();
        zv8Var.a.b(20);
        zv8Var.b();
        ta7Var2.n(s97Var);
    }

    public final void p(on6 on6Var, int i, int i2, gx4 gx4Var, int i3, Object obj, long j, long j2) {
        i(new sc7(this, on6Var, new h67(i, i2, gx4Var, i3, obj, swc.n0(j), swc.n0(j2)), (byte) 1));
    }

    @Override // zva
    public final boolean p0() {
        o08 o08Var = (o08) this.d;
        o08Var.O1(o08Var.M0(this.b, (qh7) this.c, "forward", "copy_link"));
        return false;
    }

    public final void q(on6 on6Var, int i) {
        r(on6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void r(on6 on6Var, int i, int i2, gx4 gx4Var, int i3, Object obj, long j, long j2) {
        i(new sc7(this, on6Var, new h67(i, i2, gx4Var, i3, obj, swc.n0(j), swc.n0(j2)), (byte) 0));
    }

    public final void s(on6 on6Var, int i, int i2, gx4 gx4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        i(new nh(this, on6Var, new h67(i, i2, gx4Var, i3, obj, swc.n0(j), swc.n0(j2)), iOException, z));
    }

    public final void t(on6 on6Var, int i, IOException iOException, boolean z) {
        s(on6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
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
        int[] iArr = qi9.f;
        xg8 R = xg8.R(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) R.c;
        b3d.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) R.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = fee.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                xx3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(R.D(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(xx3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            R.X();
        }
    }

    public final void v(on6 on6Var, int i, int i2, gx4 gx4Var, int i3, Object obj, long j, long j2, int i4) {
        i(new cp((Object) this, (Object) on6Var, (Object) new h67(i, i2, gx4Var, i3, obj, swc.n0(j), swc.n0(j2)), i4, (byte) 5));
    }

    public lr x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, r06.b(objArr.length, i));
        }
        fle.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public lr y(Set set) {
        if (k09.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, r06.b(objArr.length, size));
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
        A(i, 200L, k93.f);
    }

    private final void w() {
    }

    @Override // zva
    public final void J() {
    }

    @Override // c25
    public final void g(Throwable th) {
    }

    public lr(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 20;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ lr(un9 un9Var, byte b) {
        this.a = b;
        this.d = un9Var;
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

    public lr(ou9 ou9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = ou9Var;
        this.b = -1;
    }

    public lr(bt4 bt4Var, int i) {
        this.a = (byte) 5;
        this.c = bt4Var;
        this.b = i;
        this.d = new u41();
    }

    public lr(int i, kcc kccVar) {
        this.a = (byte) 18;
        this.b = i;
        this.c = kccVar;
        this.d = new yd8();
    }

    public lr(int i, kqb kqbVar, z63 z63Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = kqbVar;
        this.d = z63Var;
    }

    public lr(int i) {
        this.a = (byte) 6;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public /* synthetic */ lr(byte b, boolean z) {
        this.a = b;
    }

    public lr(gx4 gx4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = gx4Var;
        this.b = i;
        this.d = str;
    }

    public lr(lb7 lb7Var, s97 s97Var, int i) {
        this.a = (byte) 9;
        this.d = lb7Var;
        this.c = s97Var;
        this.b = i;
    }
}
