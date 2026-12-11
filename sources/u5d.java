// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class u5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su b;

    public /* synthetic */ u5d(su suVar, byte b) {
        this.a = b;
        this.b = suVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        su suVar = this.b;
        switch (b) {
            case 0:
                boolean z = suVar.a0;
                gu0 gu0Var = suVar.c0;
                if (!z) {
                    gu0Var.clearFocus();
                    am.w1(gu0Var);
                    break;
                } else {
                    gu0Var.requestFocus();
                    am.H3(gu0Var);
                    break;
                }
            default:
                suVar.B0 = true;
                if (suVar.getParent() != null) {
                    suVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    suVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
