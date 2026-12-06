// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bx implements yv0 {
    public final /* synthetic */ m a;

    public bx(m mVar) {
        this.a = mVar;
    }

    @Override // yv0
    public final at0 A() {
        return null;
    }

    @Override // yv0
    public final void b() {
        kx kxVar = this.a.M.L;
        if (kxVar != null) {
            kxVar.a(true);
        }
    }

    @Override // yv0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // yv0
    public final boolean h() {
        return false;
    }

    @Override // yv0
    public final void j() {
        m mVar = this.a;
        o oVar = mVar.M;
        kx kxVar = oVar.L;
        if (kxVar == null) {
            if (oVar.v0[0] == mVar) {
                oVar.D();
            }
        } else {
            if (kxVar.h) {
                return;
            }
            kxVar.h = true;
            kxVar.release();
            kxVar.L.p();
        }
    }

    @Override // yv0
    public final void o(int i, boolean z) {
        this.a.g(i, z);
    }

    @Override // yv0
    public final void z() {
        m mVar = this.a;
        o oVar = mVar.M;
        if (oVar.v0[0] == mVar) {
            oVar.D();
        }
    }

    @Override // yv0
    public final void a() {
    }

    @Override // yv0
    public final void c() {
    }

    @Override // yv0
    public final void d(TLRPC.Document document) {
    }

    @Override // yv0
    public final void e(String str) {
    }

    @Override // yv0
    public final void f(ArrayList arrayList) {
    }

    @Override // yv0
    public final void i(boolean z) {
    }

    @Override // yv0
    public final void k(boolean z) {
    }

    @Override // yv0
    public final void m(int i) {
    }

    @Override // yv0
    public final void p(boolean z) {
    }

    @Override // yv0
    public final void r(int i) {
    }

    @Override // yv0
    public final void s() {
    }

    @Override // yv0
    public final void t(boolean z) {
    }

    @Override // yv0
    public final void w(boolean z) {
    }

    @Override // yv0
    public final void x(int i) {
    }

    @Override // yv0
    public final void y(boolean z) {
    }

    @Override // yv0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
    }

    @Override // yv0
    public final void u(int i, int i2, boolean z) {
    }

    @Override // yv0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
    }

    @Override // yv0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }

    @Override // yv0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }
}
