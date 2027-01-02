// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class bra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;
    public final /* synthetic */ uqd c;

    public /* synthetic */ bra(bta btaVar, uqd uqdVar, byte b) {
        this.a = b;
        this.b = btaVar;
        this.c = uqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uqd uqdVar = this.c;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                rd7.w1(btaVar.a).d4(uqdVar.updates, false);
                break;
            default:
                rd7.w1(btaVar.a).d4(uqdVar.updates, false);
                break;
        }
    }
}
