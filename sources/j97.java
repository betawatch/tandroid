// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class j97 extends asb {
    public final /* synthetic */ p97 w0;

    public j97(p97 p97Var) {
        this.w0 = p97Var;
        this.g0 = p97Var.d0.G;
    }

    @Override // lsb
    public final void H(int i, int i2, t87 t87Var) {
        qv1 qv1Var;
        t87 t87Var2;
        p97 p97Var = this.w0;
        j97 j97Var = p97Var.e;
        int i3 = j97Var.v - j97Var.u;
        v97 v97Var = p97Var.d0;
        if (i3 > zg7.s1(v97Var.x).l4.W1.f()) {
            p97Var.f();
            return;
        }
        x87 x87Var = v97Var.d;
        x87Var.e = j97Var.u;
        x87Var.f = j97Var.v;
        t87 a = p97Var.a(t87Var);
        if (a != null && ((qv1Var = v97Var.d.d) == null || qv1Var.m || (t87Var2 = qv1Var.a) == null || t87Var2.e1() != a.e1())) {
            v97Var.d.d = qv1.b(i, i2, a);
        }
        v97Var.b();
        v97Var.a(true);
    }

    @Override // lsb
    public final boolean a() {
        t87 a;
        TLRPC.Message message;
        p97 p97Var = this.w0;
        if (p97Var.a == 0 && (a = p97Var.a(null)) != null && (message = a.k) != null && message.rich_message != null) {
            return false;
        }
        x87 x87Var = p97Var.d0.d;
        return x87Var == null || !x87Var.s;
    }

    @Override // lsb
    public final boolean d() {
        t87 a;
        TLRPC.Message message;
        p97 p97Var = this.w0;
        int i = p97Var.a;
        if (i != 0 || p97Var.d0.d.i) {
            return false;
        }
        return i != 0 || (a = p97Var.a(null)) == null || (message = a.k) == null || message.rich_message == null || vq9.c(p97Var.a(null));
    }

    @Override // lsb
    public final stb p() {
        return this.g0;
    }

    @Override // asb, lsb
    public final void v() {
        super.v();
        ru ruVar = this.w0.f;
        if (ruVar != null) {
            ruVar.invalidate();
        }
    }

    @Override // lsb
    public final boolean y(t87 t87Var) {
        p97 p97Var = this.w0;
        return p97Var.a == 0 && !p97Var.d0.d.i && w();
    }
}
