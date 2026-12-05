// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju b;

    public /* synthetic */ c5d(ju juVar, byte b) {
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
