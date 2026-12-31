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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fk7 implements tx2, ar2, ddh, q9f, z40, g31, h1a, v19, m12, oz8, tl1, ac2 {
    public final /* synthetic */ byte a;
    public static final /* synthetic */ fk7 b = new fk7(1);
    public static final /* synthetic */ fk7 c = new fk7(2);
    public static final fk7 d = new fk7(3);
    public static final /* synthetic */ fk7 e = new fk7(4);
    public static final /* synthetic */ fk7 f = new fk7(5);
    public static final fk7 h = new fk7(6);
    public static final fk7 n = new fk7(7);
    public static final fk7 r = new fk7(8);
    public static final fk7 s = new fk7(9);
    public static final fk7 w = new fk7(10);
    public static final fk7 x = new fk7(11);
    public static final fk7 y = new fk7(12);
    public static final /* synthetic */ fk7 H = new fk7(13);

    public /* synthetic */ fk7(byte b2) {
        this.a = b2;
    }

    public static byte[] T(vr5 vr5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(vr5Var.size());
        Iterator<E> it = vr5Var.iterator();
        while (it.hasNext()) {
            v43 v43Var = (v43) it.next();
            Bundle a = v43Var.a();
            Bitmap bitmap = v43Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                a7i.q(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(v43.x, byteArrayOutputStream.toByteArray());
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

    public static ib6 a0(wd9 wd9Var) {
        mp4 listIterator = wd9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((ww6) listIterator.next()).b == null) {
                return hyh.b(new UnsupportedOperationException());
            }
        }
        return hyh.c(wd9Var);
    }

    public static void c1(String str) {
        if (str == null || str.length() == 0) {
            throw new t60("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
        }
        if (str.startsWith("sk_")) {
            throw new t60("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
    }

    @Override // m12
    public final void A0() {
        byte b2 = this.a;
    }

    @Override // ac2
    public final boolean B0(long j) {
        return false;
    }

    @Override // ac2
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override // m12
    public final boolean G1() {
        byte b2 = this.a;
        return false;
    }

    @Override // ac2
    public final boolean H() {
        return false;
    }

    @Override // ac2
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override // tl1
    public final e I() {
        return null;
    }

    @Override // m12
    public final void I0(Object obj) {
        byte b2 = this.a;
    }

    @Override // ac2
    public final boolean K() {
        return false;
    }

    @Override // m12
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override // ac2
    public final mj8 L1() {
        return null;
    }

    @Override // ac2
    public final int M() {
        return 0;
    }

    @Override // ac2
    public final boolean N1(long j) {
        return false;
    }

    @Override // ac2
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override // ac2
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override // ac2
    public final fv1 R() {
        return null;
    }

    @Override // ac2
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override // ac2
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override // tl1
    public final boolean T0(wl1 wl1Var, float f2, float f3) {
        return false;
    }

    @Override // ac2
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override // ac2
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override // m12
    public final void V(s8d s8dVar) {
        byte b2 = this.a;
    }

    @Override // ac2
    public final boolean X() {
        return false;
    }

    @Override // ac2
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override // m12
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override // tl1
    public final long a() {
        return 0L;
    }

    @Override // q9f
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // tl1
    public final long b() {
        return 0L;
    }

    @Override // ac2
    public final boolean b0() {
        return false;
    }

    @Override // ac2
    public final boolean c() {
        return false;
    }

    @Override // ac2
    public final boolean d2(int i) {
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
    public final Object f(al4 al4Var, ix2 ix2Var) {
        vt5 vt5Var;
        int i;
        al4 al4Var2;
        ?? r8;
        if (ix2Var instanceof vt5) {
            vt5Var = (vt5) ix2Var;
            int i2 = vt5Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vt5Var.d = i2 - TLObject.FLAG_31;
                Object obj = vt5Var.b;
                i = vt5Var.d;
                String str = "";
                dy2 dy2Var = dy2.a;
                if (i != 0) {
                    x7i.b(obj);
                    zk4 zk4Var = (zk4) al4Var;
                    Task f2 = zk4Var.f();
                    try {
                        f2.getClass();
                        vt5Var.a = zk4Var;
                        vt5Var.d = 1;
                        Object a = kci.a(f2, vt5Var);
                        if (a != dy2Var) {
                            al4Var = zk4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        al4Var = zk4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        al4Var2 = al4Var;
                        r8 = "";
                        Task e3 = ((zk4) al4Var2).e();
                        e3.getClass();
                        vt5Var.a = r8;
                        vt5Var.d = 2;
                        obj = kci.a(e3, vt5Var);
                        al4Var = r8;
                    }
                    return dy2Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) vt5Var.a;
                    x7i.b(obj);
                    al4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = al4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = al4Var;
                    }
                    return new wt5(str, r83);
                }
                al4 al4Var3 = (al4) vt5Var.a;
                x7i.b(obj);
                al4Var = al4Var3;
                String str3 = ((wb0) obj).a;
                str3.getClass();
                al4 al4Var4 = al4Var;
                r8 = str3;
                al4Var2 = al4Var4;
                Task e32 = ((zk4) al4Var2).e();
                e32.getClass();
                vt5Var.a = r8;
                vt5Var.d = 2;
                obj = kci.a(e32, vt5Var);
                al4Var = r8;
            }
        }
        vt5Var = new vt5(this, ix2Var);
        Object obj2 = vt5Var.b;
        i = vt5Var.d;
        String str4 = "";
        dy2 dy2Var2 = dy2.a;
        if (i != 0) {
        }
        String str32 = ((wb0) obj2).a;
        str32.getClass();
        al4 al4Var42 = al4Var;
        r8 = str32;
        al4Var2 = al4Var42;
        Task e322 = ((zk4) al4Var2).e();
        e322.getClass();
        vt5Var.a = r8;
        vt5Var.d = 2;
        obj2 = kci.a(e322, vt5Var);
        al4Var = r8;
    }

    @Override // ac2
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override // w19
    public final Object get() {
        return ekf.a;
    }

    @Override // g31
    public final void h(h31 h31Var, r21 r21Var, ct0 ct0Var, e52 e52Var) {
        h31Var.setInOutOffset(h31Var.getMeasuredHeight());
        e52Var.accept(Float.valueOf(h31Var.getTranslationY()));
        ata ataVar = new ata((Object) h31Var, h31.IN_OUT_OFFSET_Y, 0.0f);
        ataVar.m.a(0.8f);
        ataVar.m.b(400.0f);
        ataVar.a(new f31(h31Var, ct0Var, (byte) 0));
        ataVar.b(new e31(e52Var, h31Var, (byte) 1));
        ataVar.h();
        r21Var.run();
    }

    @Override // ac2
    public final boolean h1() {
        return false;
    }

    @Override // tl1
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override // ac2
    public final /* synthetic */ boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override // ac2
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override // ac2
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override // ac2
    public final bte j2() {
        return null;
    }

    @Override // g31
    public final void l0(h31 h31Var, r21 r21Var, s21 s21Var, lx lxVar) {
        ata ataVar = new ata(h31Var, h31.IN_OUT_OFFSET_Y, h31Var.getHeight());
        ataVar.m.a(0.8f);
        ataVar.m.b(400.0f);
        ataVar.a(new nx0(s21Var, (byte) 2));
        ataVar.b(new e31(lxVar, h31Var, (byte) 0));
        ataVar.h();
        r21Var.run();
    }

    @Override // m12
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // m12
    public final void n0() {
        byte b2 = this.a;
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        return new vug((x6h) hm2Var.b(x6h.class), (w64) hm2Var.b(w64.class));
    }

    @Override // ac2
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override // ac2
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override // ac2
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override // ac2
    public final String u(long j) {
        return null;
    }

    @Override // ac2
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override // m12
    public final void x(o1 o1Var) {
        byte b2 = this.a;
        o1Var.run();
    }

    @Override // ac2
    public final int x0() {
        return 0;
    }

    @Override // ac2
    public final boolean y1() {
        return false;
    }

    @Override // ddh
    public final Object zza() {
        throw new IllegalStateException();
    }

    private final void G0() {
    }

    private final void H0() {
    }

    private final void t0() {
    }

    private final void y0() {
    }

    @Override // ac2
    public final void E1() {
    }

    @Override // ac2
    public final void W0() {
    }

    @Override // ac2
    public final void Z1() {
    }

    @Override // h1a
    public final void finish() {
    }

    @Override // ac2
    public final void i2() {
    }

    @Override // ac2
    public final void m() {
    }

    @Override // ac2
    public final void s() {
    }

    @Override // ac2
    public final void s0() {
    }

    @Override // oz8
    public final void z() {
    }

    private final void C0(Object obj) {
    }

    private final void D0(Object obj) {
    }

    private final void E(s8d s8dVar) {
    }

    private final void L(s8d s8dVar) {
    }

    @Override // ac2
    public final void A(hc2 hc2Var) {
    }

    @Override // h1a
    public final void C(hh3 hh3Var) {
    }

    @Override // ac2
    public final void D(hc2 hc2Var) {
    }

    @Override // ac2
    public final void F0(hc2 hc2Var) {
    }

    @Override // tl1
    public final void J0(wl1 wl1Var) {
    }

    @Override // ac2
    public final void J1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void K1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N(hc2 hc2Var) {
    }

    @Override // ac2
    public final void N0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P(hc2 hc2Var) {
    }

    @Override // ac2
    public final void P1(hc2 hc2Var) {
    }

    @Override // ac2
    public final void S(z77 z77Var) {
    }

    @Override // ac2
    public final void U0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void W(int i) {
    }

    @Override // ac2
    public final void X0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Y0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void Z0(hc2 hc2Var) {
    }

    @Override // ac2
    public final void a2(hc2 hc2Var) {
    }

    @Override // z40
    public final void d(String str) {
    }

    @Override // ac2
    public final void d0(z77 z77Var) {
    }

    @Override // ac2
    public final void e0(String str) {
    }

    @Override // ac2
    public final void e1(hc2 hc2Var) {
    }

    @Override // tl1
    public final void g0(long j) {
    }

    @Override // tl1
    public final void h0(kxb kxbVar) {
    }

    @Override // ac2
    public final void i0(hc2 hc2Var) {
    }

    @Override // tl1
    public final void k(wl1 wl1Var) {
    }

    @Override // ac2
    public final void k2(hc2 hc2Var) {
    }

    @Override // ac2
    public final void n1(w77 w77Var) {
    }

    @Override // tl1
    public final void o0(wl1 wl1Var) {
    }

    @Override // tl1
    public final void p(wl1 wl1Var) {
    }

    @Override // ac2
    public final void q(hc2 hc2Var) {
    }

    @Override // h1a
    public final void v(float f2) {
    }

    @Override // ac2
    public final void w1(hc2 hc2Var) {
    }

    @Override // tl1
    public final void z0(wl1 wl1Var) {
    }

    @Override // ac2
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override // ac2
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // ac2
    public final void M1(String str, String str2) {
    }

    @Override // tl1
    public final void Q(wl1 wl1Var, int i) {
    }

    @Override // ac2
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // z40
    public final void e(String str, Throwable th) {
    }

    @Override // ac2
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override // ac2
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // tl1
    public final void l(wl1 wl1Var, String str) {
    }

    @Override // ac2
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override // ac2
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override // oz8
    public final void r(int i, Serializable serializable) {
    }

    @Override // ac2
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override // ac2
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override // ac2
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override // ac2
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // tl1
    public final void F(ha2 ha2Var, TLRPC.Document document, dbd dbdVar) {
    }

    @Override // ac2
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override // ac2
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // tl1
    public final void O0(wl1 wl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override // ac2
    public final void P0(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void X1(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void d1(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override // tl1
    public final void n(wl1 wl1Var, int i, int i2) {
    }

    @Override // ac2
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override // ac2
    public final void w(hc2 hc2Var, float f2, float f3) {
    }

    @Override // ac2
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override // ac2
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
    }

    @Override // ac2
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override // ac2
    public final void r0(hc2 hc2Var, float f2, float f3, boolean z) {
    }

    @Override // ac2
    public final void G(hc2 hc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // ac2
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // ac2
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    @Override // tl1
    public final void y(wl1 wl1Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    private final void g(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void j(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    @Override // ac2
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
    }

    private final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void b1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // ac2
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
