// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v09 implements fq7 {
    public final int a;
    public final dsb b;
    public final int c;
    public final m55 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public v09(int i, dsb dsbVar, kxc kxcVar, int i2, m55 m55Var) {
        this.a = i;
        this.b = dsbVar;
        this.c = i2;
        this.d = m55Var;
        jq7.f(i).a(this, jq7.a2);
        sc4.I(i);
        if (!sc4.M(dsbVar, null, true, true).exists()) {
            sc4.I(i).a0(dsbVar, kxcVar, 3, 1);
        }
        a();
    }

    public final void a() {
        if (this.e || this.f) {
            return;
        }
        sc4.I(this.a);
        if (sc4.M(this.b, null, true, true).exists()) {
            this.f = true;
            jq7.f(this.a).n(this, jq7.a2);
            sc4.I(this.a);
            Utilities.e.b(new u09(this, sc4.M(this.b, null, true, true), (byte) 0));
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.a2) {
            a();
        }
    }
}
