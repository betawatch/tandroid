// default package

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qh7 implements tw2, eq2, wch, r9f, y40, b31, xw9, my8, z02, gw8, ml1, gb2 {
    public final /* synthetic */ byte a;
    public static final /* synthetic */ qh7 b = new qh7(1);
    public static final /* synthetic */ qh7 c = new qh7(2);
    public static final qh7 d = new qh7(3);
    public static final /* synthetic */ qh7 e = new qh7(4);
    public static final /* synthetic */ qh7 f = new qh7(5);
    public static final qh7 h = new qh7(6);
    public static final qh7 n = new qh7(7);
    public static final qh7 r = new qh7(8);
    public static final qh7 s = new qh7(9);
    public static final qh7 w = new qh7(10);
    public static final qh7 x = new qh7(11);
    public static final qh7 y = new qh7(12);
    public static final /* synthetic */ qh7 H = new qh7(13);

    public /* synthetic */ qh7(byte b2) {
        this.a = b2;
    }

    public static f96 C(da9 da9Var) {
        sn4 listIterator = da9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((pu6) listIterator.next()).b == null) {
                return fyh.b(new UnsupportedOperationException());
            }
        }
        return fyh.c(da9Var);
    }

    public static void b0(String str) {
        if (str == null || str.length() == 0) {
            throw new s60("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new s60("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    public static byte[] y(xp5 xp5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(xp5Var.size());
        Iterator<E> it = xp5Var.iterator();
        while (it.hasNext()) {
            s33 s33Var = (s33) it.next();
            Bundle a = s33Var.a();
            Bitmap bitmap = s33Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                d7i.q(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(s33.x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(a);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    @Override // gb2
    public final boolean A0() {
        return false;
    }

    @Override // ml1
    public final e B() {
        return null;
    }

    @Override // gb2
    public final boolean B2(long j) {
        return false;
    }

    @Override // gb2
    public final String D(long j) {
        return null;
    }

    @Override // b31
    public final void E(c31 c31Var, m21 m21Var, n21 n21Var, lx lxVar) {
        eoa eoaVar = new eoa(c31Var, c31.IN_OUT_OFFSET_Y, c31Var.getHeight());
        eoaVar.m.a(0.8f);
        eoaVar.m.b(400.0f);
        eoaVar.a(new jx0(n21Var, (byte) 2));
        eoaVar.b(new z21(lxVar, c31Var, (byte) 0));
        eoaVar.h();
        m21Var.run();
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        return new oug((q6h) ll2Var.b(q6h.class), (e54) ll2Var.b(e54.class));
    }

    @Override // gb2
    public final boolean I0(nb2 nb2Var, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        return true;
    }

    @Override // z02
    public final void J(o1 o1Var) {
        byte b2 = this.a;
        o1Var.run();
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        return false;
    }

    @Override // z02
    public final void O0() {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        return false;
    }

    @Override // gb2
    public final boolean P1() {
        return false;
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        return op1.a(n57Var);
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        return false;
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        return false;
    }

    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean W2(int i) {
        return false;
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        return false;
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        return false;
    }

    @Override // gb2
    public final int Z0() {
        return 0;
    }

    @Override // gb2
    public final jt1 Z2() {
        return null;
    }

    @Override // ml1
    public final long a() {
        return 0L;
    }

    @Override // r9f
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // ml1
    public final long b() {
        return 0L;
    }

    @Override // gb2
    public final boolean c() {
        return false;
    }

    @Override // gb2
    public final boolean c0() {
        return false;
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        i4h.u(nb2Var.getContext(), str);
    }

    @Override // z02
    public final void d1() {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        return false;
    }

    @Override // gb2
    public final boolean e0() {
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:(6:11|12|13|(1:15)|16|17)(2:20|21))(2:22|23))(6:30|31|32|33|(1:35)|28)|24|25|26))|43|6|7|(0)(0)|24|25|26|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0084, code lost:
    
        if (r7 != r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008e, code lost:
    
        android.util.Log.w("FirebaseSessions", "Error getting Firebase installation id .", r7);
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006b, code lost:
    
        r7 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(gj4 gj4Var, jw2 jw2Var) {
        xr5 xr5Var;
        int i;
        gj4 gj4Var2;
        ?? r8;
        if (jw2Var instanceof xr5) {
            xr5Var = (xr5) jw2Var;
            int i2 = xr5Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xr5Var.d = i2 - TLObject.FLAG_31;
                Object obj = xr5Var.b;
                i = xr5Var.d;
                String str = "";
                dx2 dx2Var = dx2.a;
                if (i != 0) {
                    d8i.b(obj);
                    fj4 fj4Var = (fj4) gj4Var;
                    Task f2 = fj4Var.f();
                    try {
                        f2.getClass();
                        xr5Var.a = fj4Var;
                        xr5Var.d = 1;
                        Object a = udi.a(f2, xr5Var);
                        if (a != dx2Var) {
                            gj4Var = fj4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        gj4Var = fj4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        gj4Var2 = gj4Var;
                        r8 = "";
                        Task e3 = ((fj4) gj4Var2).e();
                        e3.getClass();
                        xr5Var.a = r8;
                        xr5Var.d = 2;
                        obj = udi.a(e3, xr5Var);
                        gj4Var = r8;
                    }
                    return dx2Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) xr5Var.a;
                    d8i.b(obj);
                    gj4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = gj4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = gj4Var;
                    }
                    return new yr5(str, r83);
                }
                gj4 gj4Var3 = (gj4) xr5Var.a;
                d8i.b(obj);
                gj4Var = gj4Var3;
                String str3 = ((vb0) obj).a;
                str3.getClass();
                gj4 gj4Var4 = gj4Var;
                r8 = str3;
                gj4Var2 = gj4Var4;
                Task e32 = ((fj4) gj4Var2).e();
                e32.getClass();
                xr5Var.a = r8;
                xr5Var.d = 2;
                obj = udi.a(e32, xr5Var);
                gj4Var = r8;
            }
        }
        xr5Var = new xr5(this, jw2Var);
        Object obj2 = xr5Var.b;
        i = xr5Var.d;
        String str4 = "";
        dx2 dx2Var2 = dx2.a;
        if (i != 0) {
        }
        String str32 = ((vb0) obj2).a;
        str32.getClass();
        gj4 gj4Var42 = gj4Var;
        r8 = str32;
        gj4Var2 = gj4Var42;
        Task e322 = ((fj4) gj4Var2).e();
        e322.getClass();
        xr5Var.a = r8;
        xr5Var.d = 2;
        obj2 = udi.a(e322, xr5Var);
        gj4Var = r8;
    }

    @Override // gb2
    public final boolean f1(long j) {
        return false;
    }

    @Override // b31
    public final void g(c31 c31Var, m21 m21Var, zs0 zs0Var, r42 r42Var) {
        c31Var.setInOutOffset(c31Var.getMeasuredHeight());
        r42Var.accept(Float.valueOf(c31Var.getTranslationY()));
        eoa eoaVar = new eoa((Object) c31Var, c31.IN_OUT_OFFSET_Y, 0.0f);
        eoaVar.m.a(0.8f);
        eoaVar.m.b(400.0f);
        eoaVar.a(new a31(c31Var, zs0Var, (byte) 0));
        eoaVar.b(new z21(r42Var, c31Var, (byte) 1));
        eoaVar.h();
        m21Var.run();
    }

    @Override // gb2
    public final int g0() {
        return 0;
    }

    @Override // ny8
    public final Object get() {
        return dkf.a;
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        return 0;
    }

    @Override // gb2
    public final boolean i2() {
        return false;
    }

    @Override // gb2
    public final tu1 k0() {
        return null;
    }

    @Override // z02
    public final void k1(Object obj) {
        byte b2 = this.a;
    }

    @Override // ml1, gb2
    public final boolean l() {
        byte b2 = this.a;
        return true;
    }

    @Override // ml1
    public final boolean m0(pl1 pl1Var, float f2, float f3) {
        return false;
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        return false;
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        return false;
    }

    @Override // z02
    public final boolean s2() {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        return false;
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        return null;
    }

    @Override // gb2
    public final boolean v0() {
        return false;
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        return null;
    }

    @Override // z02
    public final boolean x0() {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final sg8 z2() {
        return null;
    }

    @Override // wch
    public final Object zza() {
        throw new IllegalStateException();
    }

    private final void F() {
    }

    private final void H() {
    }

    private final void T() {
    }

    private final void U() {
    }

    @Override // gw8
    public final void S() {
    }

    @Override // gb2
    public final void T2() {
    }

    @Override // gb2
    public final void U0() {
    }

    @Override // gb2
    public final void Y2() {
    }

    @Override // xw9
    public final void finish() {
    }

    @Override // gb2
    public final void p() {
    }

    @Override // gb2
    public final void p2() {
    }

    @Override // gb2
    public final void y1() {
    }

    @Override // gb2
    public final void z() {
    }

    private final void N(Object obj) {
    }

    private final void Q(Object obj) {
    }

    private final void w(w8d w8dVar) {
    }

    private final void x(w8d w8dVar) {
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
    }

    @Override // gb2
    public final void C1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void E0(String str) {
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
    }

    @Override // ml1
    public final void M(long j) {
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
    }

    @Override // ml1
    public final void O(cvb cvbVar) {
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
    }

    @Override // ml1
    public final void R(pl1 pl1Var) {
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
    }

    @Override // ml1
    public final void W(pl1 pl1Var) {
    }

    @Override // ml1
    public final void X(pl1 pl1Var) {
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
    }

    @Override // y40
    public final void d(String str) {
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
    }

    @Override // xw9
    public final void j(float f2) {
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
    }

    @Override // gb2
    public final void j1(nb2 nb2Var) {
    }

    @Override // xw9
    public final void m(fg3 fg3Var) {
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
    }

    @Override // ml1
    public final void o(pl1 pl1Var) {
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
    }

    @Override // ml1
    public final void u(pl1 pl1Var) {
    }

    @Override // gb2
    public final void u0(int i) {
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void w2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
    }

    @Override // gb2
    public final void A2(String str, String str2) {
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
    }

    @Override // ml1
    public final void K(pl1 pl1Var, int i) {
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
    }

    @Override // y40
    public final void e(String str, Throwable th) {
    }

    @Override // gw8
    public final void h(int i, Serializable serializable) {
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ml1
    public final void r(pl1 pl1Var, String str) {
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
    }

    @Override // gb2
    public final void Q2(nb2 nb2Var, float f2, float f3) {
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // ml1
    public final void f0(pl1 pl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // ml1
    public final void n(n92 n92Var, dsb dsbVar, hbd hbdVar) {
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f2, float f3) {
    }

    @Override // ml1
    public final void t(pl1 pl1Var, int i, int i2) {
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f2, float f3) {
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    @Override // gb2
    public final void T0(nb2 nb2Var, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // gb2
    public final void Z(nb2 nb2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f2, float f3) {
    }

    @Override // ml1
    public final void v(pl1 pl1Var, aqc aqcVar, boolean z, float f2, float f3) {
    }

    private final void i(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void k(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void Y(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f2, float f3, boolean z) {
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
