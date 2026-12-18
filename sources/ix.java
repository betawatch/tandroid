// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ix implements qw0 {
    public final /* synthetic */ m a;

    public ix(m mVar) {
        this.a = mVar;
    }

    @Override // qw0
    public final tt0 A() {
        return null;
    }

    @Override // qw0
    public final void b() {
        rx rxVar = this.a.P.O;
        if (rxVar != null) {
            rxVar.a(true);
        }
    }

    @Override // qw0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // qw0
    public final boolean h() {
        return false;
    }

    @Override // qw0
    public final void j() {
        m mVar = this.a;
        o oVar = mVar.P;
        rx rxVar = oVar.O;
        if (rxVar == null) {
            if (oVar.y0[0] == mVar) {
                oVar.D();
            }
        } else {
            if (rxVar.h) {
                return;
            }
            rxVar.h = true;
            rxVar.release();
            rxVar.O.p();
        }
    }

    @Override // qw0
    public final void o(int i, boolean z) {
        this.a.g(i, z);
    }

    @Override // qw0
    public final void z() {
        m mVar = this.a;
        o oVar = mVar.P;
        if (oVar.y0[0] == mVar) {
            oVar.D();
        }
    }

    @Override // qw0
    public final void a() {
    }

    @Override // qw0
    public final void c() {
    }

    @Override // qw0
    public final void s() {
    }

    @Override // qw0
    public final void d(TLRPC.Document document) {
    }

    @Override // qw0
    public final void e(String str) {
    }

    @Override // qw0
    public final void f(ArrayList arrayList) {
    }

    @Override // qw0
    public final void i(boolean z) {
    }

    @Override // qw0
    public final void k(boolean z) {
    }

    @Override // qw0
    public final void m(int i) {
    }

    @Override // qw0
    public final void p(boolean z) {
    }

    @Override // qw0
    public final void r(int i) {
    }

    @Override // qw0
    public final void t(boolean z) {
    }

    @Override // qw0
    public final void w(boolean z) {
    }

    @Override // qw0
    public final void x(int i) {
    }

    @Override // qw0
    public final void y(boolean z) {
    }

    @Override // qw0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
    }

    @Override // qw0
    public final void u(int i, int i2, boolean z) {
    }

    @Override // qw0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
    }

    @Override // qw0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }

    @Override // qw0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }
}
