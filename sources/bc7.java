// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class bc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ krb c;

    public /* synthetic */ bc7(rd7 rd7Var, krb krbVar, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = krbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        krb krbVar = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                if (i21.a) {
                    xc4.b("checkLastDialogMessage for " + krbVar.id + " has not message");
                }
                if (rd7Var.getMediaDataController().U(krbVar.id, 0L) == null) {
                    krb krbVar2 = (krb) rd7Var.W.f(krbVar.id);
                    if (krbVar2 != null) {
                        if (i21.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(krbVar.id);
                            sb.append(" current dialog top message ");
                            b50.q(krbVar2.top_message, sb);
                        }
                        if (krbVar2.top_message == 0) {
                            rd7Var.V(3, krbVar.id, false);
                            break;
                        }
                    } else {
                        if (i21.a) {
                            xc4.b("checkLastDialogMessage for " + krbVar.id + " current dialog not found");
                        }
                        hg7 messagesStorage = rd7Var.getMessagesStorage();
                        messagesStorage.a.b(new vd6((Object) messagesStorage, krbVar.id, (Object) new bc7(rd7Var, krbVar, (byte) 2), (byte) 20));
                        break;
                    }
                }
                break;
            case 1:
                rd7Var.Z0.e(krbVar.id);
                break;
            default:
                rd7Var.V(3, krbVar.id, false);
                break;
        }
    }
}
