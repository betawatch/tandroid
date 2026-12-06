// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class eqb extends iqb {
    public int d;

    @Override // iqb
    public final int a(rqb rqbVar, kqb kqbVar, dqb dqbVar, int i, boolean z) {
        return Math.max(0, this.a - dqbVar.a(kqbVar, i));
    }

    @Override // iqb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // iqb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // iqb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
