// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt b;

    public /* synthetic */ k1d(wt wtVar, byte b) {
        this.a = b;
        this.b = wtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wt wtVar = this.b;
        switch (b) {
            case 0:
                boolean z = wtVar.a0;
                xs0 xs0Var = wtVar.c0;
                if (!z) {
                    xs0Var.clearFocus();
                    hl.u1(xs0Var);
                    break;
                } else {
                    xs0Var.requestFocus();
                    hl.F3(xs0Var);
                    break;
                }
            default:
                wtVar.B0 = true;
                if (wtVar.getParent() != null) {
                    wtVar.getParent().requestDisallowInterceptTouchEvent(true);
                }
                try {
                    wtVar.performHapticFeedback(0, 1);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
