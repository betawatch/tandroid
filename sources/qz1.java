// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qz1 implements hi8 {
    public boolean a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ ls6 d;
    public final /* synthetic */ sz1 e;

    public qz1(sz1 sz1Var, Object obj, Object obj2, ls6 ls6Var) {
        this.e = sz1Var;
        this.b = obj;
        this.c = obj2;
        this.d = ls6Var;
    }

    @Override // hi8
    public final CharSequence B(int i) {
        return null;
    }

    @Override // hi8
    public final int D(int i, pkc pkcVar) {
        return 0;
    }

    @Override // hi8
    public final void E(boolean z) {
        this.a = z;
    }

    @Override // hi8
    public final int G() {
        return 0;
    }

    @Override // hi8
    public final boolean H() {
        return true;
    }

    @Override // hi8
    public final boolean J() {
        return false;
    }

    @Override // hi8
    public final boolean K() {
        return false;
    }

    @Override // hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        this.e.B(null, this.b, null, this.c, z, i2, i3, this.d, this.a);
    }

    @Override // hi8
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return null;
    }

    @Override // hi8
    public final boolean N() {
        return true;
    }

    @Override // hi8
    public final boolean O() {
        return false;
    }

    @Override // hi8
    public final boolean P() {
        return false;
    }

    @Override // hi8
    public final boolean Q() {
        return false;
    }

    @Override // hi8
    public final int R(Object obj) {
        return 0;
    }

    @Override // hi8
    public final int S(int i) {
        return 0;
    }

    @Override // hi8
    public final boolean T() {
        return false;
    }

    @Override // hi8
    public final boolean U() {
        return true;
    }

    @Override // hi8
    public final t87 V() {
        return null;
    }

    @Override // hi8
    public final long a() {
        return 0L;
    }

    @Override // hi8
    public final boolean a0() {
        return false;
    }

    @Override // hi8
    public final boolean b() {
        return false;
    }

    @Override // hi8
    public final String c0() {
        return "";
    }

    @Override // hi8
    public final ArrayList d() {
        return null;
    }

    @Override // hi8
    public final CharSequence d0(int i) {
        return null;
    }

    @Override // hi8
    public final void e() {
        jc1 jc1Var;
        tc1 d0 = PhotoViewer.r0().d0();
        if (d0 == null || (jc1Var = d0.f) == null) {
            return;
        }
        gw3 gw3Var = jc1Var.a;
        gw3Var.requestFocus();
        mw3 mw3Var = jc1Var.Q;
        if (mw3Var != null) {
            ((w22) ((sfd) mw3Var).a).v(gw3Var);
        } else {
            ol.F3(gw3Var);
        }
    }

    @Override // hi8
    public final boolean h() {
        return false;
    }

    @Override // hi8
    public final boolean i() {
        return false;
    }

    @Override // hi8
    public final gr5 k(int i) {
        return null;
    }

    @Override // hi8
    public final boolean l() {
        return true;
    }

    @Override // hi8
    public final boolean o() {
        return false;
    }

    @Override // hi8
    public final boolean p() {
        return false;
    }

    @Override // hi8
    public final boolean q() {
        return false;
    }

    @Override // hi8
    public final boolean s() {
        return true;
    }

    @Override // hi8
    public final boolean t() {
        return false;
    }

    @Override // hi8
    public final HashMap u() {
        return null;
    }

    @Override // hi8
    public final boolean v() {
        return false;
    }

    @Override // hi8
    public final boolean w(int i) {
        return false;
    }

    @Override // hi8
    public final int x() {
        return 0;
    }

    @Override // hi8
    public final boolean y() {
        return true;
    }

    @Override // hi8
    public final boolean z() {
        return this.a;
    }

    @Override // hi8
    public final void A(int i) {
    }

    @Override // hi8
    public final void C() {
    }

    @Override // hi8
    public final void F() {
    }

    @Override // hi8
    public final void I() {
    }

    @Override // hi8
    public final void W() {
    }

    @Override // hi8
    public final void X(int i) {
    }

    @Override // hi8
    public final void Y(bw1 bw1Var) {
    }

    @Override // hi8
    public final void Z(int i) {
    }

    @Override // hi8
    public final void b0(int i) {
    }

    @Override // hi8
    public final void c(pkc pkcVar) {
    }

    @Override // hi8
    public final void f(CharSequence charSequence) {
    }

    @Override // hi8
    public final void j() {
    }

    @Override // hi8
    public final void m() {
    }

    @Override // hi8
    public final void n() {
    }

    @Override // hi8
    public final void r() {
    }

    @Override // hi8
    public final void g(String str, String str2, boolean z) {
    }
}
