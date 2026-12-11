// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz b;

    public /* synthetic */ r8a(zz zzVar, byte b) {
        this.a = b;
        this.b = zzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zz zzVar = this.b;
        switch (b) {
            case 0:
                am.H3(((v7a) zzVar.g2).h);
                break;
            default:
                zzVar.requestFocus();
                break;
        }
    }
}
