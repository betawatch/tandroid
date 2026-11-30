// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q91 b;

    public /* synthetic */ o91(q91 q91Var, byte b) {
        this.a = b;
        this.b = q91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q91 q91Var = this.b;
        switch (b) {
            case 0:
                q91Var.x = false;
                q91Var.c();
                break;
            default:
                q91Var.a.setVisibility(4);
                break;
        }
    }
}
