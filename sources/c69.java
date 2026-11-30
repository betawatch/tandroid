// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo0 b;
    public final /* synthetic */ s59 c;

    public /* synthetic */ c69(jo0 jo0Var, s59 s59Var, byte b) {
        this.a = b;
        this.b = jo0Var;
        this.c = s59Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s59 s59Var = this.c;
        jo0 jo0Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new c69(jo0Var, s59Var, (byte) 1));
                break;
            default:
                jo0Var.removeView(s59Var);
                break;
        }
    }
}
