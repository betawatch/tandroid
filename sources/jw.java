// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jw implements uu0 {
    public final /* synthetic */ m a;

    public jw(m mVar) {
        this.a = mVar;
    }

    @Override // uu0
    public final wr0 A() {
        return null;
    }

    @Override // uu0
    public final void b() {
        sw swVar = this.a.M.L;
        if (swVar != null) {
            swVar.a(true);
        }
    }

    @Override // uu0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // uu0
    public final boolean h() {
        return false;
    }

    @Override // uu0
    public final void j() {
        m mVar = this.a;
        o oVar = mVar.M;
        sw swVar = oVar.L;
        if (swVar == null) {
            if (oVar.v0[0] == mVar) {
                oVar.D();
            }
        } else {
            if (swVar.h) {
                return;
            }
            swVar.h = true;
            swVar.release();
            swVar.L.p();
        }
    }

    @Override // uu0
    public final void o(int i, boolean z) {
        this.a.g(i, z);
    }

    @Override // uu0
    public final void z() {
        m mVar = this.a;
        o oVar = mVar.M;
        if (oVar.v0[0] == mVar) {
            oVar.D();
        }
    }

    @Override // uu0
    public final void a() {
    }

    @Override // uu0
    public final void c() {
    }

    @Override // uu0
    public final void s() {
    }

    @Override // uu0
    public final void d(TLRPC.Document document) {
    }

    @Override // uu0
    public final void e(String str) {
    }

    @Override // uu0
    public final void f(ArrayList arrayList) {
    }

    @Override // uu0
    public final void i(boolean z) {
    }

    @Override // uu0
    public final void k(boolean z) {
    }

    @Override // uu0
    public final void m(int i) {
    }

    @Override // uu0
    public final void p(boolean z) {
    }

    @Override // uu0
    public final void r(int i) {
    }

    @Override // uu0
    public final void t(boolean z) {
    }

    @Override // uu0
    public final void w(boolean z) {
    }

    @Override // uu0
    public final void x(int i) {
    }

    @Override // uu0
    public final void y(boolean z) {
    }

    @Override // uu0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
    }

    @Override // uu0
    public final void u(int i, int i2, boolean z) {
    }

    @Override // uu0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
    }

    @Override // uu0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }

    @Override // uu0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }
}
