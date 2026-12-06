// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class os0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ us0 b;

    public /* synthetic */ os0(us0 us0Var, byte b) {
        this.a = b;
        this.b = us0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        us0 us0Var = this.b;
        switch (b) {
            case 0:
                us0Var.l0();
                break;
            default:
                us0Var.getSendMessagesHelper().q0(tea.b("/start", us0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
