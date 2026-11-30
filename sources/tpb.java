// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vpb b;
    public final /* synthetic */ upb c;

    public /* synthetic */ tpb(vpb vpbVar, upb upbVar, byte b) {
        this.a = b;
        this.b = vpbVar;
        this.c = upbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        upb upbVar = this.c;
        vpb vpbVar = this.b;
        switch (b) {
            case 0:
                vpbVar.a(upbVar);
                break;
            case 1:
                vpbVar.a(upbVar);
                break;
            default:
                vpbVar.a(upbVar);
                break;
        }
    }
}
