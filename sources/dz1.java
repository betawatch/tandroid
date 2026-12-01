// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dz1 implements qh8 {
    public boolean a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ sr6 d;
    public final /* synthetic */ fz1 e;

    public dz1(fz1 fz1Var, Object obj, Object obj2, sr6 sr6Var) {
        this.e = fz1Var;
        this.b = obj;
        this.c = obj2;
        this.d = sr6Var;
    }

    @Override // qh8
    public final CharSequence B(int i) {
        return null;
    }

    @Override // qh8
    public final int D(int i, sjc sjcVar) {
        return 0;
    }

    @Override // qh8
    public final void E(boolean z) {
        this.a = z;
    }

    @Override // qh8
    public final int G() {
        return 0;
    }

    @Override // qh8
    public final boolean H() {
        return true;
    }

    @Override // qh8
    public final boolean J() {
        return false;
    }

    @Override // qh8
    public final boolean K() {
        return false;
    }

    @Override // qh8
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        this.e.B(null, this.b, null, this.c, z, i2, i3, this.d, this.a);
    }

    @Override // qh8
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return null;
    }

    @Override // qh8
    public final boolean N() {
        return true;
    }

    @Override // qh8
    public final boolean O() {
        return false;
    }

    @Override // qh8
    public final boolean P() {
        return false;
    }

    @Override // qh8
    public final boolean Q() {
        return false;
    }

    @Override // qh8
    public final int R(Object obj) {
        return 0;
    }

    @Override // qh8
    public final int S(int i) {
        return 0;
    }

    @Override // qh8
    public final boolean T() {
        return false;
    }

    @Override // qh8
    public final boolean U() {
        return true;
    }

    @Override // qh8
    public final a87 V() {
        return null;
    }

    @Override // qh8
    public final long a() {
        return 0L;
    }

    @Override // qh8
    public final boolean a0() {
        return false;
    }

    @Override // qh8
    public final boolean b() {
        return false;
    }

    @Override // qh8
    public final String c0() {
        return "";
    }

    @Override // qh8
    public final ArrayList d() {
        return null;
    }

    @Override // qh8
    public final CharSequence d0(int i) {
        return null;
    }

    @Override // qh8
    public final void e() {
        xb1 xb1Var;
        hc1 d0 = PhotoViewer.r0().d0();
        if (d0 == null || (xb1Var = d0.f) == null) {
            return;
        }
        nv3 nv3Var = xb1Var.a;
        nv3Var.requestFocus();
        tv3 tv3Var = xb1Var.Q;
        if (tv3Var != null) {
            ((j22) ((red) tv3Var).a).w(nv3Var);
        } else {
            gl.F3(nv3Var);
        }
    }

    @Override // qh8
    public final boolean h() {
        return false;
    }

    @Override // qh8
    public final boolean i() {
        return false;
    }

    @Override // qh8
    public final mq5 k(int i) {
        return null;
    }

    @Override // qh8
    public final boolean l() {
        return true;
    }

    @Override // qh8
    public final boolean o() {
        return false;
    }

    @Override // qh8
    public final boolean p() {
        return false;
    }

    @Override // qh8
    public final boolean q() {
        return false;
    }

    @Override // qh8
    public final boolean s() {
        return true;
    }

    @Override // qh8
    public final boolean t() {
        return false;
    }

    @Override // qh8
    public final HashMap u() {
        return null;
    }

    @Override // qh8
    public final boolean v() {
        return false;
    }

    @Override // qh8
    public final boolean w(int i) {
        return false;
    }

    @Override // qh8
    public final int x() {
        return 0;
    }

    @Override // qh8
    public final boolean y() {
        return true;
    }

    @Override // qh8
    public final boolean z() {
        return this.a;
    }

    @Override // qh8
    public final void A(int i) {
    }

    @Override // qh8
    public final void C() {
    }

    @Override // qh8
    public final void F() {
    }

    @Override // qh8
    public final void I() {
    }

    @Override // qh8
    public final void W() {
    }

    @Override // qh8
    public final void X(int i) {
    }

    @Override // qh8
    public final void Y(ov1 ov1Var) {
    }

    @Override // qh8
    public final void Z(int i) {
    }

    @Override // qh8
    public final void b0(int i) {
    }

    @Override // qh8
    public final void c(sjc sjcVar) {
    }

    @Override // qh8
    public final void f(CharSequence charSequence) {
    }

    @Override // qh8
    public final void j() {
    }

    @Override // qh8
    public final void m() {
    }

    @Override // qh8
    public final void n() {
    }

    @Override // qh8
    public final void r() {
    }

    @Override // qh8
    public final void g(String str, String str2, boolean z) {
    }
}
