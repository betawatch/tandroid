// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ws0 b;

    public /* synthetic */ ss0(ws0 ws0Var, byte b) {
        this.a = b;
        this.b = ws0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ws0 ws0Var = this.b;
        switch (b) {
            case 0:
                ws0Var.t0();
                break;
            default:
                ws0Var.getSendMessagesHelper().q0(s6a.f("/start", ws0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
