// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t5d implements sv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y5d b;

    public /* synthetic */ t5d(y5d y5dVar, byte b) {
        this.a = b;
        this.b = y5dVar;
    }

    @Override // sv3
    public final void a(l1b l1bVar, float f, float f2) {
        byte b = this.a;
        y5d y5dVar = this.b;
        switch (b) {
            case 0:
                y5dVar.c.setScaleX(f);
                y5dVar.c.setScaleY(f);
                break;
            default:
                y5dVar.Q = f2;
                break;
        }
    }
}
