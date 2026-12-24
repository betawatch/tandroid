// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e61 b;
    public final /* synthetic */ d61 c;

    public /* synthetic */ c61(e61 e61Var, d61 d61Var, byte b) {
        this.a = b;
        this.b = e61Var;
        this.c = d61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        d61 d61Var = this.c;
        e61 e61Var = this.b;
        switch (b) {
            case 0:
                e61Var.a.post(new c61(e61Var, d61Var, b2));
                break;
            default:
                e61Var.f0 = false;
                da2 da2Var = e61Var.a;
                da2Var.getMessageObject().N0 = true;
                d61Var.f.clear();
                da2Var.invalidate();
                break;
        }
    }
}
