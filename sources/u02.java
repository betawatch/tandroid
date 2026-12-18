// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u02 implements ps8 {
    public boolean a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ p07 d;
    public final /* synthetic */ w02 e;

    public u02(w02 w02Var, Object obj, Object obj2, p07 p07Var) {
        this.e = w02Var;
        this.b = obj;
        this.c = obj2;
        this.d = p07Var;
    }

    @Override // ps8
    public final CharSequence B(int i) {
        return null;
    }

    @Override // ps8
    public final int D(int i, byc bycVar) {
        return 0;
    }

    @Override // ps8
    public final void E(boolean z) {
        this.a = z;
    }

    @Override // ps8
    public final int G() {
        return 0;
    }

    @Override // ps8
    public final boolean H() {
        return true;
    }

    @Override // ps8
    public final boolean J() {
        return false;
    }

    @Override // ps8
    public final boolean K() {
        return false;
    }

    @Override // ps8
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        this.e.B(null, this.b, null, this.c, z, i2, i3, this.d, this.a);
    }

    @Override // ps8
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return null;
    }

    @Override // ps8
    public final boolean N() {
        return true;
    }

    @Override // ps8
    public final boolean O() {
        return false;
    }

    @Override // ps8
    public final boolean P() {
        return false;
    }

    @Override // ps8
    public final boolean Q() {
        return false;
    }

    @Override // ps8
    public final int R(Object obj) {
        return 0;
    }

    @Override // ps8
    public final int S(int i) {
        return 0;
    }

    @Override // ps8
    public final boolean T() {
        return false;
    }

    @Override // ps8
    public final boolean U() {
        return true;
    }

    @Override // ps8
    public final ug7 V() {
        return null;
    }

    @Override // ps8
    public final long a() {
        return 0L;
    }

    @Override // ps8
    public final boolean a0() {
        return false;
    }

    @Override // ps8
    public final boolean b() {
        return false;
    }

    @Override // ps8
    public final String c0() {
        return "";
    }

    @Override // ps8
    public final ArrayList d() {
        return null;
    }

    @Override // ps8
    public final CharSequence d0(int i) {
        return null;
    }

    @Override // ps8
    public final void e() {
        od1 od1Var;
        yd1 c0 = PhotoViewer.q0().c0();
        if (c0 == null || (od1Var = c0.f) == null) {
            return;
        }
        sz3 sz3Var = od1Var.a;
        sz3Var.requestFocus();
        xz3 xz3Var = od1Var.T;
        if (xz3Var != null) {
            ((d42) ((sud) xz3Var).b).v(sz3Var);
        } else {
            cm.H3(sz3Var);
        }
    }

    @Override // ps8
    public final boolean h() {
        return false;
    }

    @Override // ps8
    public final boolean i() {
        return false;
    }

    @Override // ps8
    public final sy5 k(int i) {
        return null;
    }

    @Override // ps8
    public final boolean l() {
        return true;
    }

    @Override // ps8
    public final boolean o() {
        return false;
    }

    @Override // ps8
    public final boolean p() {
        return false;
    }

    @Override // ps8
    public final boolean q() {
        return false;
    }

    @Override // ps8
    public final boolean s() {
        return true;
    }

    @Override // ps8
    public final boolean t() {
        return false;
    }

    @Override // ps8
    public final HashMap u() {
        return null;
    }

    @Override // ps8
    public final boolean v() {
        return false;
    }

    @Override // ps8
    public final boolean w(int i) {
        return false;
    }

    @Override // ps8
    public final int x() {
        return 0;
    }

    @Override // ps8
    public final boolean y() {
        return true;
    }

    @Override // ps8
    public final boolean z() {
        return this.a;
    }

    @Override // ps8
    public final void C() {
    }

    @Override // ps8
    public final void F() {
    }

    @Override // ps8
    public final void I() {
    }

    @Override // ps8
    public final void W() {
    }

    @Override // ps8
    public final void j() {
    }

    @Override // ps8
    public final void m() {
    }

    @Override // ps8
    public final void n() {
    }

    @Override // ps8
    public final void r() {
    }

    @Override // ps8
    public final void A(int i) {
    }

    @Override // ps8
    public final void X(int i) {
    }

    @Override // ps8
    public final void Y(zw1 zw1Var) {
    }

    @Override // ps8
    public final void Z(int i) {
    }

    @Override // ps8
    public final void b0(int i) {
    }

    @Override // ps8
    public final void c(byc bycVar) {
    }

    @Override // ps8
    public final void f(CharSequence charSequence) {
    }

    @Override // ps8
    public final void g(String str, String str2, boolean z) {
    }
}
