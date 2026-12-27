// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hy implements kx0 {
    public final /* synthetic */ m a;

    public hy(m mVar) {
        this.a = mVar;
    }

    @Override // kx0
    public final ou0 A() {
        return null;
    }

    @Override // kx0
    public final void b() {
        qy qyVar = this.a.P.O;
        if (qyVar != null) {
            qyVar.a(true);
        }
    }

    @Override // kx0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // kx0
    public final boolean h() {
        return false;
    }

    @Override // kx0
    public final void j() {
        m mVar = this.a;
        o oVar = mVar.P;
        qy qyVar = oVar.O;
        if (qyVar == null) {
            if (oVar.y0[0] == mVar) {
                oVar.D();
            }
        } else {
            if (qyVar.h) {
                return;
            }
            qyVar.h = true;
            qyVar.release();
            qyVar.O.p();
        }
    }

    @Override // kx0
    public final void o(int i, boolean z) {
        this.a.g(i, z);
    }

    @Override // kx0
    public final void z() {
        m mVar = this.a;
        o oVar = mVar.P;
        if (oVar.y0[0] == mVar) {
            oVar.D();
        }
    }

    @Override // kx0
    public final void a() {
    }

    @Override // kx0
    public final void c() {
    }

    @Override // kx0
    public final void s() {
    }

    @Override // kx0
    public final void d(TLRPC.Document document) {
    }

    @Override // kx0
    public final void e(String str) {
    }

    @Override // kx0
    public final void f(ArrayList arrayList) {
    }

    @Override // kx0
    public final void i(boolean z) {
    }

    @Override // kx0
    public final void k(boolean z) {
    }

    @Override // kx0
    public final void m(int i) {
    }

    @Override // kx0
    public final void p(boolean z) {
    }

    @Override // kx0
    public final void r(int i) {
    }

    @Override // kx0
    public final void t(boolean z) {
    }

    @Override // kx0
    public final void w(boolean z) {
    }

    @Override // kx0
    public final void x(int i) {
    }

    @Override // kx0
    public final void y(boolean z) {
    }

    @Override // kx0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
    }

    @Override // kx0
    public final void u(int i, int i2, boolean z) {
    }

    @Override // kx0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
    }

    @Override // kx0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }

    @Override // kx0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }
}
