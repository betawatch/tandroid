// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;

    public /* synthetic */ eaa(jaa jaaVar, byte b) {
        this.a = b;
        this.b = jaaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.Y0(true);
                break;
            case 1:
                jaaVar.d1(true, false);
                break;
            case 2:
                jaaVar.T0();
                break;
            case 3:
                jaaVar.d1(true, false);
                break;
            case 4:
                jaaVar.d1(true, false);
                break;
            case 5:
                jaaVar.d1(true, false);
                break;
            case 6:
                jaaVar.V1.clear();
                jaaVar.W1.clear();
                jaaVar.dismiss();
                break;
            default:
                jaaVar.dismiss();
                break;
        }
    }
}
