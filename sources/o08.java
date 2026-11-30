// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r08 b;

    public /* synthetic */ o08(r08 r08Var, byte b) {
        this.a = b;
        this.b = r08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r08 r08Var = this.b;
        switch (b) {
            case 0:
                r08Var.c = null;
                es8 es8Var = r08Var.a;
                if (es8Var != null) {
                    es8Var.a0();
                    break;
                }
                break;
            default:
                r08Var.b();
                break;
        }
    }
}
