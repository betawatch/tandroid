// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k12 implements ys8 {
    public boolean a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ f17 d;
    public final /* synthetic */ m12 e;

    public k12(m12 m12Var, Object obj, Object obj2, f17 f17Var) {
        this.e = m12Var;
        this.b = obj;
        this.c = obj2;
        this.d = f17Var;
    }

    @Override // ys8
    public final CharSequence B(int i) {
        return null;
    }

    @Override // ys8
    public final int D(int i, die dieVar) {
        return 0;
    }

    @Override // ys8
    public final void E(boolean z) {
        this.a = z;
    }

    @Override // ys8
    public final int G() {
        return 0;
    }

    @Override // ys8
    public final boolean H() {
        return true;
    }

    @Override // ys8
    public final boolean J() {
        return false;
    }

    @Override // ys8
    public final boolean K() {
        return false;
    }

    @Override // ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        this.e.B(null, this.b, null, this.c, z, i2, i3, this.d, this.a);
    }

    @Override // ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return null;
    }

    @Override // ys8
    public final boolean N() {
        return true;
    }

    @Override // ys8
    public final boolean O() {
        return false;
    }

    @Override // ys8
    public final boolean P() {
        return false;
    }

    @Override // ys8
    public final boolean Q() {
        return false;
    }

    @Override // ys8
    public final int R(Object obj) {
        return 0;
    }

    @Override // ys8
    public final int S(int i) {
        return 0;
    }

    @Override // ys8
    public final boolean T() {
        return false;
    }

    @Override // ys8
    public final boolean U() {
        return true;
    }

    @Override // ys8
    public final hh7 V() {
        return null;
    }

    @Override // ys8
    public final long a() {
        return 0L;
    }

    @Override // ys8
    public final boolean a0() {
        return false;
    }

    @Override // ys8
    public final boolean b() {
        return false;
    }

    @Override // ys8
    public final String c0() {
        return "";
    }

    @Override // ys8
    public final ArrayList d() {
        return null;
    }

    @Override // ys8
    public final CharSequence d0(int i) {
        return null;
    }

    @Override // ys8
    public final void e() {
        ge1 ge1Var;
        qe1 d0 = PhotoViewer.s0().d0();
        if (d0 == null || (ge1Var = d0.f) == null) {
            return;
        }
        u04 u04Var = ge1Var.a;
        u04Var.requestFocus();
        z04 z04Var = ge1Var.T;
        if (z04Var != null) {
            ((s42) ((xef) z04Var).b).v(u04Var);
        } else {
            an.J3(u04Var);
        }
    }

    @Override // ys8
    public final boolean h() {
        return false;
    }

    @Override // ys8
    public final boolean i() {
        return false;
    }

    @Override // ys8
    public final oz5 k(int i) {
        return null;
    }

    @Override // ys8
    public final boolean l() {
        return true;
    }

    @Override // ys8
    public final boolean o() {
        return false;
    }

    @Override // ys8
    public final boolean p() {
        return false;
    }

    @Override // ys8
    public final boolean q() {
        return false;
    }

    @Override // ys8
    public final boolean s() {
        return true;
    }

    @Override // ys8
    public final boolean t() {
        return false;
    }

    @Override // ys8
    public final HashMap u() {
        return null;
    }

    @Override // ys8
    public final boolean v() {
        return false;
    }

    @Override // ys8
    public final boolean w(int i) {
        return false;
    }

    @Override // ys8
    public final int x() {
        return 0;
    }

    @Override // ys8
    public final boolean y() {
        return true;
    }

    @Override // ys8
    public final boolean z() {
        return this.a;
    }

    @Override // ys8
    public final void C() {
    }

    @Override // ys8
    public final void F() {
    }

    @Override // ys8
    public final void I() {
    }

    @Override // ys8
    public final void W() {
    }

    @Override // ys8
    public final void j() {
    }

    @Override // ys8
    public final void m() {
    }

    @Override // ys8
    public final void n() {
    }

    @Override // ys8
    public final void r() {
    }

    @Override // ys8
    public final void A(int i) {
    }

    @Override // ys8
    public final void X(int i) {
    }

    @Override // ys8
    public final void Y(qx1 qx1Var) {
    }

    @Override // ys8
    public final void Z(int i) {
    }

    @Override // ys8
    public final void b0(int i) {
    }

    @Override // ys8
    public final void c(die dieVar) {
    }

    @Override // ys8
    public final void f(CharSequence charSequence) {
    }

    @Override // ys8
    public final void g(String str, String str2, boolean z) {
    }
}
