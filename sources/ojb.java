// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ojb implements yn4 {
    public final /* synthetic */ gkb a;

    public ojb(gkb gkbVar) {
        this.a = gkbVar;
    }

    @Override // yn4
    public final void setInvert(float f) {
        gkb gkbVar = this.a;
        bm.m3(gkbVar.n, f > 0.5f);
        bm.p3(gkbVar.n, f > 0.5f);
    }

    @Override // yn4
    public final void invalidate() {
    }
}
