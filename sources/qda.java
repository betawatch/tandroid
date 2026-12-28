// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ ezc c;

    public /* synthetic */ qda(vfa vfaVar, ezc ezcVar, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = ezcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ezc ezcVar = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.getMessagesController().f4(ezcVar, false);
                break;
            default:
                vfaVar.getMessagesController().f4(ezcVar, false);
                break;
        }
    }
}
