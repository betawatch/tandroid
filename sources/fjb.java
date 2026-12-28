// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class fjb implements hp4 {
    public final /* synthetic */ xjb a;

    public fjb(xjb xjbVar) {
        this.a = xjbVar;
    }

    @Override // hp4
    public final void setInvert(float f) {
        xjb xjbVar = this.a;
        nm.o3(xjbVar.n, f > 0.5f);
        nm.r3(xjbVar.n, f > 0.5f);
    }

    @Override // hp4
    public final void invalidate() {
    }
}
