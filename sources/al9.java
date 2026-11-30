// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class al9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em9 b;
    public final /* synthetic */ mk0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ al9(em9 em9Var, mk0 mk0Var, int i, byte b) {
        this.a = b;
        this.b = em9Var;
        this.c = mk0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View F1;
        byte b = this.a;
        int i = this.d;
        mk0 mk0Var = this.c;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                F1 = mk0Var != null ? em9Var.F1(mk0Var) : null;
                if (F1 instanceof aq9) {
                    aq9 aq9Var = (aq9) F1;
                    aq9Var.A();
                    aq9Var.getEditText().setSelection(Math.min(i, aq9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                F1 = mk0Var != null ? em9Var.F1(mk0Var) : null;
                if (F1 instanceof aq9) {
                    aq9 aq9Var2 = (aq9) F1;
                    aq9Var2.A();
                    aq9Var2.getEditText().setSelection(Math.min(i, aq9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View F12 = em9Var.F1(mk0Var);
                if (F12 instanceof aq9) {
                    aq9 aq9Var3 = (aq9) F12;
                    aq9Var3.A();
                    aq9Var3.getEditText().setSelection(Math.max(0, Math.min(i, aq9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View F13 = em9Var.F1(mk0Var);
                if (F13 instanceof aq9) {
                    aq9 aq9Var4 = (aq9) F13;
                    aq9Var4.A();
                    aq9Var4.getEditText().setSelection(Math.max(0, Math.min(i, aq9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View F14 = em9Var.F1(mk0Var);
                if (F14 instanceof aq9) {
                    aq9 aq9Var5 = (aq9) F14;
                    aq9Var5.A();
                    aq9Var5.getEditText().setSelection(Math.max(0, Math.min(i, aq9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View F15 = em9Var.F1(mk0Var);
                if (F15 instanceof aq9) {
                    aq9 aq9Var6 = (aq9) F15;
                    aq9Var6.A();
                    aq9Var6.getEditText().setSelection(Math.max(0, Math.min(i, aq9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
