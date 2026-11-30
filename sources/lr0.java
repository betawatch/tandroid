// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr0 b;

    public /* synthetic */ lr0(rr0 rr0Var, byte b) {
        this.a = b;
        this.b = rr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rr0 rr0Var = this.b;
        switch (b) {
            case 0:
                rr0Var.k0();
                break;
            default:
                rr0Var.getSendMessagesHelper().q0(iba.b("/start", rr0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
