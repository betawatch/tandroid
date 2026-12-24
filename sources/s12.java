// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s12 implements cu8 {
    public boolean a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ a27 d;
    public final /* synthetic */ u12 e;

    public s12(u12 u12Var, Object obj, Object obj2, a27 a27Var) {
        this.e = u12Var;
        this.b = obj;
        this.c = obj2;
        this.d = a27Var;
    }

    @Override // cu8
    public final CharSequence B(int i) {
        return null;
    }

    @Override // cu8
    public final int D(int i, n0d n0dVar) {
        return 0;
    }

    @Override // cu8
    public final void E(boolean z) {
        this.a = z;
    }

    @Override // cu8
    public final int G() {
        return 0;
    }

    @Override // cu8
    public final boolean H() {
        return true;
    }

    @Override // cu8
    public final boolean J() {
        return false;
    }

    @Override // cu8
    public final boolean K() {
        return false;
    }

    @Override // cu8
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        this.e.B(null, this.b, null, this.c, z, i2, i3, this.d, this.a);
    }

    @Override // cu8
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return null;
    }

    @Override // cu8
    public final boolean N() {
        return true;
    }

    @Override // cu8
    public final boolean O() {
        return false;
    }

    @Override // cu8
    public final boolean P() {
        return false;
    }

    @Override // cu8
    public final boolean Q() {
        return false;
    }

    @Override // cu8
    public final int R(Object obj) {
        return 0;
    }

    @Override // cu8
    public final int S(int i) {
        return 0;
    }

    @Override // cu8
    public final boolean T() {
        return false;
    }

    @Override // cu8
    public final boolean U() {
        return true;
    }

    @Override // cu8
    public final fi7 V() {
        return null;
    }

    @Override // cu8
    public final long a() {
        return 0L;
    }

    @Override // cu8
    public final boolean a0() {
        return false;
    }

    @Override // cu8
    public final boolean b() {
        return false;
    }

    @Override // cu8
    public final String c0() {
        return "";
    }

    @Override // cu8
    public final ArrayList d() {
        return null;
    }

    @Override // cu8
    public final CharSequence d0(int i) {
        return null;
    }

    @Override // cu8
    public final void e() {
        ne1 ne1Var;
        xe1 d0 = PhotoViewer.r0().d0();
        if (d0 == null || (ne1Var = d0.f) == null) {
            return;
        }
        a14 a14Var = ne1Var.a;
        a14Var.requestFocus();
        f14 f14Var = ne1Var.T;
        if (f14Var != null) {
            ((a52) ((fxd) f14Var).b).v(a14Var);
        } else {
            cn.I3(a14Var);
        }
    }

    @Override // cu8
    public final boolean h() {
        return false;
    }

    @Override // cu8
    public final boolean i() {
        return false;
    }

    @Override // cu8
    public final zz5 k(int i) {
        return null;
    }

    @Override // cu8
    public final boolean l() {
        return true;
    }

    @Override // cu8
    public final boolean o() {
        return false;
    }

    @Override // cu8
    public final boolean p() {
        return false;
    }

    @Override // cu8
    public final boolean q() {
        return false;
    }

    @Override // cu8
    public final boolean s() {
        return true;
    }

    @Override // cu8
    public final boolean t() {
        return false;
    }

    @Override // cu8
    public final HashMap u() {
        return null;
    }

    @Override // cu8
    public final boolean v() {
        return false;
    }

    @Override // cu8
    public final boolean w(int i) {
        return false;
    }

    @Override // cu8
    public final int x() {
        return 0;
    }

    @Override // cu8
    public final boolean y() {
        return true;
    }

    @Override // cu8
    public final boolean z() {
        return this.a;
    }

    @Override // cu8
    public final void C() {
    }

    @Override // cu8
    public final void F() {
    }

    @Override // cu8
    public final void I() {
    }

    @Override // cu8
    public final void W() {
    }

    @Override // cu8
    public final void j() {
    }

    @Override // cu8
    public final void m() {
    }

    @Override // cu8
    public final void n() {
    }

    @Override // cu8
    public final void r() {
    }

    @Override // cu8
    public final void A(int i) {
    }

    @Override // cu8
    public final void X(int i) {
    }

    @Override // cu8
    public final void Y(yx1 yx1Var) {
    }

    @Override // cu8
    public final void Z(int i) {
    }

    @Override // cu8
    public final void b0(int i) {
    }

    @Override // cu8
    public final void c(n0d n0dVar) {
    }

    @Override // cu8
    public final void f(CharSequence charSequence) {
    }

    @Override // cu8
    public final void g(String str, String str2, boolean z) {
    }
}
