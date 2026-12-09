// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p0d implements cv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v0d b;

    public /* synthetic */ p0d(v0d v0dVar, byte b) {
        this.a = b;
        this.b = v0dVar;
    }

    @Override // cv3
    public final void a(fya fyaVar, float f, float f2) {
        byte b = this.a;
        v0d v0dVar = this.b;
        switch (b) {
            case 0:
                v0dVar.c.setScaleX(f);
                v0dVar.c.setScaleY(f);
                break;
            default:
                v0dVar.Q = f2;
                break;
        }
    }
}
