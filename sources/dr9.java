// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class dr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs9 b;
    public final /* synthetic */ nm0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ dr9(fs9 fs9Var, nm0 nm0Var, int i, byte b) {
        this.a = b;
        this.b = fs9Var;
        this.c = nm0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View L1;
        byte b = this.a;
        int i = this.d;
        nm0 nm0Var = this.c;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                L1 = nm0Var != null ? fs9Var.L1(nm0Var) : null;
                if (L1 instanceof bw9) {
                    bw9 bw9Var = (bw9) L1;
                    bw9Var.A();
                    bw9Var.getEditText().setSelection(Math.min(i, bw9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                L1 = nm0Var != null ? fs9Var.L1(nm0Var) : null;
                if (L1 instanceof bw9) {
                    bw9 bw9Var2 = (bw9) L1;
                    bw9Var2.A();
                    bw9Var2.getEditText().setSelection(Math.min(i, bw9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View L12 = fs9Var.L1(nm0Var);
                if (L12 instanceof bw9) {
                    bw9 bw9Var3 = (bw9) L12;
                    bw9Var3.A();
                    bw9Var3.getEditText().setSelection(Math.max(0, Math.min(i, bw9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View L13 = fs9Var.L1(nm0Var);
                if (L13 instanceof bw9) {
                    bw9 bw9Var4 = (bw9) L13;
                    bw9Var4.A();
                    bw9Var4.getEditText().setSelection(Math.max(0, Math.min(i, bw9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View L14 = fs9Var.L1(nm0Var);
                if (L14 instanceof bw9) {
                    bw9 bw9Var5 = (bw9) L14;
                    bw9Var5.A();
                    bw9Var5.getEditText().setSelection(Math.max(0, Math.min(i, bw9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View L15 = fs9Var.L1(nm0Var);
                if (L15 instanceof bw9) {
                    bw9 bw9Var6 = (bw9) L15;
                    bw9Var6.A();
                    bw9Var6.getEditText().setSelection(Math.max(0, Math.min(i, bw9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
