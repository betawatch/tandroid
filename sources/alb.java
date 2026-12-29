// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class alb implements ip4 {
    public final /* synthetic */ rlb a;

    public alb(rlb rlbVar) {
        this.a = rlbVar;
    }

    @Override // ip4
    public final void setInvert(float f) {
        rlb rlbVar = this.a;
        nm.o3(rlbVar.n, f > 0.5f);
        nm.r3(rlbVar.n, f > 0.5f);
    }

    @Override // ip4
    public final void invalidate() {
    }
}
