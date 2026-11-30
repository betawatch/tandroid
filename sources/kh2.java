// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh2 b;

    public /* synthetic */ kh2(lh2 lh2Var, byte b) {
        this.a = b;
        this.b = lh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lh2 lh2Var = this.b;
        switch (b) {
            case 0:
                wa waVar = lh2Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
            default:
                wa waVar2 = lh2Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    break;
                }
                break;
        }
    }
}
