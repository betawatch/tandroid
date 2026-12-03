// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n3d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju b;

    public /* synthetic */ n3d(ju juVar, byte b) {
        this.a = b;
        this.b = juVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ju juVar = this.b;
        switch (b) {
            case 0:
                boolean z = juVar.a0;
                wt0 wt0Var = juVar.c0;
                if (!z) {
                    wt0Var.clearFocus();
                    pl.v1(wt0Var);
                    break;
                } else {
                    wt0Var.requestFocus();
                    pl.G3(wt0Var);
                    break;
                }
            default:
                juVar.B0 = true;
                if (juVar.getParent() != null) {
                    juVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    juVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
