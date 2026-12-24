// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jy implements px0 {
    public final /* synthetic */ m a;

    public jy(m mVar) {
        this.a = mVar;
    }

    @Override // px0
    public final tu0 A() {
        return null;
    }

    @Override // px0
    public final void b() {
        sy syVar = this.a.P.O;
        if (syVar != null) {
            syVar.a(true);
        }
    }

    @Override // px0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // px0
    public final boolean h() {
        return false;
    }

    @Override // px0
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

    @Override // px0
    public final void o(int i, boolean z) {
        this.a.g(i, z);
    }

    @Override // px0
    public final void z() {
        m mVar = this.a;
        o oVar = mVar.P;
        if (oVar.y0[0] == mVar) {
            oVar.D();
        }
    }

    @Override // px0
    public final void a() {
    }

    @Override // px0
    public final void c() {
    }

    @Override // px0
    public final void s() {
    }

    @Override // px0
    public final void d(TLRPC.Document document) {
    }

    @Override // px0
    public final void e(String str) {
    }

    @Override // px0
    public final void f(ArrayList arrayList) {
    }

    @Override // px0
    public final void i(boolean z) {
    }

    @Override // px0
    public final void k(boolean z) {
    }

    @Override // px0
    public final void m(int i) {
    }

    @Override // px0
    public final void p(boolean z) {
    }

    @Override // px0
    public final void r(int i) {
    }

    @Override // px0
    public final void t(boolean z) {
    }

    @Override // px0
    public final void w(boolean z) {
    }

    @Override // px0
    public final void x(int i) {
    }

    @Override // px0
    public final void y(boolean z) {
    }

    @Override // px0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
    }

    @Override // px0
    public final void u(int i, int i2, boolean z) {
    }

    @Override // px0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
    }

    @Override // px0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }

    @Override // px0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }
}
