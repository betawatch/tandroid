// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jy implements ox0 {
    public final /* synthetic */ m a;

    public jy(m mVar) {
        this.a = mVar;
    }

    @Override // ox0
    public final su0 A() {
        return null;
    }

    @Override // ox0
    public final void b() {
        sy syVar = this.a.P.O;
        if (syVar != null) {
            syVar.a(true);
        }
    }

    @Override // ox0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // ox0
    public final boolean h() {
        return false;
    }

    @Override // ox0
    public final void j() {
        m mVar = this.a;
        o oVar = mVar.P;
        sy syVar = oVar.O;
        if (syVar == null) {
            if (oVar.y0[0] == mVar) {
                oVar.D();
            }
        } else {
            if (syVar.h) {
                return;
            }
            syVar.h = true;
            syVar.release();
            syVar.O.p();
        }
    }

    @Override // ox0
    public final void o(int i, boolean z) {
        this.a.g(i, z);
    }

    @Override // ox0
    public final void z() {
        m mVar = this.a;
        o oVar = mVar.P;
        if (oVar.y0[0] == mVar) {
            oVar.D();
        }
    }

    @Override // ox0
    public final void a() {
    }

    @Override // ox0
    public final void c() {
    }

    @Override // ox0
    public final void s() {
    }

    @Override // ox0
    public final void d(TLRPC.Document document) {
    }

    @Override // ox0
    public final void e(String str) {
    }

    @Override // ox0
    public final void f(ArrayList arrayList) {
    }

    @Override // ox0
    public final void i(boolean z) {
    }

    @Override // ox0
    public final void k(boolean z) {
    }

    @Override // ox0
    public final void m(int i) {
    }

    @Override // ox0
    public final void p(boolean z) {
    }

    @Override // ox0
    public final void r(int i) {
    }

    @Override // ox0
    public final void t(boolean z) {
    }

    @Override // ox0
    public final void w(boolean z) {
    }

    @Override // ox0
    public final void x(int i) {
    }

    @Override // ox0
    public final void y(boolean z) {
    }

    @Override // ox0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
    }

    @Override // ox0
    public final void u(int i, int i2, boolean z) {
    }

    @Override // ox0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
    }

    @Override // ox0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }

    @Override // ox0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }
}
