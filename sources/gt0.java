// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt0 b;

    public /* synthetic */ gt0(kt0 kt0Var, byte b) {
        this.a = b;
        this.b = kt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kt0 kt0Var = this.b;
        switch (b) {
            case 0:
                kt0Var.t0();
                break;
            default:
                kt0Var.getSendMessagesHelper().q0(mha.c("/start", kt0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                break;
        }
    }
}
