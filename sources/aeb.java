// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class aeb implements ul4 {
    public final /* synthetic */ seb a;

    public aeb(seb sebVar) {
        this.a = sebVar;
    }

    @Override // ul4
    public final void setInvert(float f) {
        seb sebVar = this.a;
        hm.j3(sebVar.n, f > 0.5f);
        hm.m3(sebVar.n, f > 0.5f);
    }

    @Override // ul4
    public final void invalidate() {
    }
}
