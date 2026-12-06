// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class sib implements tn4 {
    public final /* synthetic */ kjb a;

    public sib(kjb kjbVar) {
        this.a = kjbVar;
    }

    @Override // tn4
    public final void setInvert(float f) {
        kjb kjbVar = this.a;
        ul.l3(kjbVar.n, f > 0.5f);
        ul.o3(kjbVar.n, f > 0.5f);
    }

    @Override // tn4
    public final void invalidate() {
    }
}
