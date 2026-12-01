// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class iw implements gv0 {
    public final /* synthetic */ m a;

    public iw(m mVar) {
        this.a = mVar;
    }

    @Override // gv0
    public final is0 A() {
        return null;
    }

    @Override // gv0
    public final void b() {
        rw rwVar = this.a.M.L;
        if (rwVar != null) {
            rwVar.a(true);
        }
    }

    @Override // gv0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // gv0
    public final boolean h() {
        return false;
    }

    @Override // gv0
    public final void j() {
        m mVar = this.a;
        o oVar = mVar.M;
        rw rwVar = oVar.L;
        if (rwVar == null) {
            if (oVar.v0[0] == mVar) {
                oVar.D();
            }
        } else {
            if (rwVar.h) {
                return;
            }
            rwVar.h = true;
            rwVar.release();
            rwVar.L.p();
        }
    }

    @Override // gv0
    public final void o(int i, boolean z) {
        this.a.g(i, z);
    }

    @Override // gv0
    public final void z() {
        m mVar = this.a;
        o oVar = mVar.M;
        if (oVar.v0[0] == mVar) {
            oVar.D();
        }
    }

    @Override // gv0
    public final void a() {
    }

    @Override // gv0
    public final void c() {
    }

    @Override // gv0
    public final void d(TLRPC.Document document) {
    }

    @Override // gv0
    public final void e(String str) {
    }

    @Override // gv0
    public final void f(ArrayList arrayList) {
    }

    @Override // gv0
    public final void i(boolean z) {
    }

    @Override // gv0
    public final void k(boolean z) {
    }

    @Override // gv0
    public final void m(int i) {
    }

    @Override // gv0
    public final void p(boolean z) {
    }

    @Override // gv0
    public final void r(int i) {
    }

    @Override // gv0
    public final void s() {
    }

    @Override // gv0
    public final void t(boolean z) {
    }

    @Override // gv0
    public final void w(boolean z) {
    }

    @Override // gv0
    public final void x(int i) {
    }

    @Override // gv0
    public final void y(boolean z) {
    }

    @Override // gv0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
    }

    @Override // gv0
    public final void u(int i, int i2, boolean z) {
    }

    @Override // gv0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
    }

    @Override // gv0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }

    @Override // gv0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }
}
