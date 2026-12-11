// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class h0d implements av3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0d b;

    public /* synthetic */ h0d(m0d m0dVar, byte b) {
        this.a = b;
        this.b = m0dVar;
    }

    @Override // av3
    public final void a(zxa zxaVar, float f, float f2) {
        byte b = this.a;
        m0d m0dVar = this.b;
        switch (b) {
            case 0:
                m0dVar.c.setScaleX(f);
                m0dVar.c.setScaleY(f);
                break;
            default:
                m0dVar.Q = f2;
                break;
        }
    }
}
