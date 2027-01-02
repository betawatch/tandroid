// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class oh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni9 b;
    public final /* synthetic */ em0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ oh9(ni9 ni9Var, em0 em0Var, int i, byte b) {
        this.a = b;
        this.b = ni9Var;
        this.c = em0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View L1;
        byte b = this.a;
        int i = this.d;
        em0 em0Var = this.c;
        ni9 ni9Var = this.b;
        switch (b) {
            case 0:
                L1 = em0Var != null ? ni9Var.L1(em0Var) : null;
                if (L1 instanceof wl9) {
                    wl9 wl9Var = (wl9) L1;
                    wl9Var.A();
                    wl9Var.getEditText().setSelection(Math.min(i, wl9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                L1 = em0Var != null ? ni9Var.L1(em0Var) : null;
                if (L1 instanceof wl9) {
                    wl9 wl9Var2 = (wl9) L1;
                    wl9Var2.A();
                    wl9Var2.getEditText().setSelection(Math.min(i, wl9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View L12 = ni9Var.L1(em0Var);
                if (L12 instanceof wl9) {
                    wl9 wl9Var3 = (wl9) L12;
                    wl9Var3.A();
                    wl9Var3.getEditText().setSelection(Math.max(0, Math.min(i, wl9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View L13 = ni9Var.L1(em0Var);
                if (L13 instanceof wl9) {
                    wl9 wl9Var4 = (wl9) L13;
                    wl9Var4.A();
                    wl9Var4.getEditText().setSelection(Math.max(0, Math.min(i, wl9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View L14 = ni9Var.L1(em0Var);
                if (L14 instanceof wl9) {
                    wl9 wl9Var5 = (wl9) L14;
                    wl9Var5.A();
                    wl9Var5.getEditText().setSelection(Math.max(0, Math.min(i, wl9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View L15 = ni9Var.L1(em0Var);
                if (L15 instanceof wl9) {
                    wl9 wl9Var6 = (wl9) L15;
                    wl9Var6.A();
                    wl9Var6.getEditText().setSelection(Math.max(0, Math.min(i, wl9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
