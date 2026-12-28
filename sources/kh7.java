// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class kh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ yxb c;

    public /* synthetic */ kh7(gj7 gj7Var, yxb yxbVar, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = yxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yxb yxbVar = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                if (y21.a) {
                    tg4.b("checkLastDialogMessage for " + yxbVar.id + " has not message");
                }
                if (gj7Var.getMediaDataController().U(yxbVar.id, 0L) == null) {
                    yxb yxbVar2 = (yxb) gj7Var.W.f(yxbVar.id);
                    if (yxbVar2 != null) {
                        if (y21.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(yxbVar.id);
                            sb.append(" current dialog top message ");
                            h50.q(yxbVar2.top_message, sb);
                        }
                        if (yxbVar2.top_message == 0) {
                            gj7Var.V(3, yxbVar.id, false);
                            break;
                        }
                    } else {
                        if (y21.a) {
                            tg4.b("checkLastDialogMessage for " + yxbVar.id + " current dialog not found");
                        }
                        xl7 messagesStorage = gj7Var.getMessagesStorage();
                        messagesStorage.a.b(new ti6((Object) messagesStorage, yxbVar.id, (Object) new kh7(gj7Var, yxbVar, (byte) 2), (byte) 21));
                        break;
                    }
                }
                break;
            case 1:
                gj7Var.Z0.e(yxbVar.id);
                break;
            default:
                gj7Var.V(3, yxbVar.id, false);
                break;
        }
    }
}
