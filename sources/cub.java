// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class cub implements kt4 {
    public final /* synthetic */ uub a;

    public cub(uub uubVar) {
        this.a = uubVar;
    }

    @Override // kt4
    public final void setInvert(float f) {
        uub uubVar = this.a;
        cn.n3(uubVar.n, f > 0.5f);
        cn.q3(uubVar.n, f > 0.5f);
    }

    @Override // kt4
    public final void invalidate() {
    }
}
