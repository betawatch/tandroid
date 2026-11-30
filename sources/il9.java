// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class il9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em9 b;
    public final /* synthetic */ mk0 c;

    public /* synthetic */ il9(em9 em9Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = em9Var;
        this.c = mk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mk0 mk0Var = this.c;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                View F1 = em9Var.F1(mk0Var);
                if (F1 instanceof aq9) {
                    aq9 aq9Var = (aq9) F1;
                    aq9Var.A();
                    aq9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                em9Var.c3(mk0Var);
                break;
            case 2:
                em9Var.c3(mk0Var);
                break;
            case 3:
                em9Var.d3(mk0Var);
                break;
            case 4:
                em9Var.c3(mk0Var);
                break;
            default:
                em9Var.c3(mk0Var);
                break;
        }
    }
}
