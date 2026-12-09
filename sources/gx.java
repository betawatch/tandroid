// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gx implements dw0 {
    public final /* synthetic */ m a;

    public gx(m mVar) {
        this.a = mVar;
    }

    @Override // dw0
    public final ft0 A() {
        return null;
    }

    @Override // dw0
    public final void b() {
        px pxVar = this.a.M.L;
        if (pxVar != null) {
            pxVar.a(true);
        }
    }

    @Override // dw0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // dw0
    public final boolean h() {
        return false;
    }

    @Override // dw0
    public final void j() {
        m mVar = this.a;
        o oVar = mVar.M;
        px pxVar = oVar.L;
        if (pxVar == null) {
            if (oVar.v0[0] == mVar) {
                oVar.D();
            }
        } else {
            if (pxVar.h) {
                return;
            }
            pxVar.h = true;
            pxVar.release();
            pxVar.L.p();
        }
    }

    @Override // dw0
    public final void o(int i, boolean z) {
        this.a.g(i, z);
    }

    @Override // dw0
    public final void z() {
        m mVar = this.a;
        o oVar = mVar.M;
        if (oVar.v0[0] == mVar) {
            oVar.D();
        }
    }

    @Override // dw0
    public final void a() {
    }

    @Override // dw0
    public final void c() {
    }

    @Override // dw0
    public final void d(TLRPC.Document document) {
    }

    @Override // dw0
    public final void e(String str) {
    }

    @Override // dw0
    public final void f(ArrayList arrayList) {
    }

    @Override // dw0
    public final void i(boolean z) {
    }

    @Override // dw0
    public final void k(boolean z) {
    }

    @Override // dw0
    public final void m(int i) {
    }

    @Override // dw0
    public final void p(boolean z) {
    }

    @Override // dw0
    public final void r(int i) {
    }

    @Override // dw0
    public final void s() {
    }

    @Override // dw0
    public final void t(boolean z) {
    }

    @Override // dw0
    public final void w(boolean z) {
    }

    @Override // dw0
    public final void x(int i) {
    }

    @Override // dw0
    public final void y(boolean z) {
    }

    @Override // dw0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
    }

    @Override // dw0
    public final void u(int i, int i2, boolean z) {
    }

    @Override // dw0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
    }

    @Override // dw0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }

    @Override // dw0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }
}
