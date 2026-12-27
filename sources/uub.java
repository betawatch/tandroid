// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class uub implements ft4 {
    public final /* synthetic */ lvb a;

    public uub(lvb lvbVar) {
        this.a = lvbVar;
    }

    @Override // ft4
    public final void setInvert(float f) {
        lvb lvbVar = this.a;
        an.o3(lvbVar.n, f > 0.5f);
        an.r3(lvbVar.n, f > 0.5f);
    }

    @Override // ft4
    public final void invalidate() {
    }
}
