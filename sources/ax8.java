// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ax8(px8 px8Var, int i, byte b) {
        this.a = b;
        this.b = px8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        px8 px8Var = this.b;
        switch (b) {
            case 0:
                px8Var.f.scrollBy(0, i);
                break;
            default:
                wa waVar = px8Var.f;
                if (waVar != null) {
                    waVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
