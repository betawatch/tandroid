// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sgb b;

    public /* synthetic */ b18(sgb sgbVar, byte b) {
        this.a = b;
        this.b = sgbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sgb sgbVar = this.b;
        switch (b) {
            case 0:
                r18 r18Var = sgbVar.i2;
                if (r18Var != null) {
                    r18Var.D0();
                    break;
                }
                break;
            default:
                sgbVar.y2.q1.setVisibility(8);
                break;
        }
    }
}
