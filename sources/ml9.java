// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ml9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om9 b;
    public final /* synthetic */ hm0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ ml9(om9 om9Var, hm0 hm0Var, int i, byte b) {
        this.a = b;
        this.b = om9Var;
        this.c = hm0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View L1;
        byte b = this.a;
        int i = this.d;
        hm0 hm0Var = this.c;
        om9 om9Var = this.b;
        switch (b) {
            case 0:
                L1 = hm0Var != null ? om9Var.L1(hm0Var) : null;
                if (L1 instanceof cq9) {
                    cq9 cq9Var = (cq9) L1;
                    cq9Var.A();
                    cq9Var.getEditText().setSelection(Math.min(i, cq9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                L1 = hm0Var != null ? om9Var.L1(hm0Var) : null;
                if (L1 instanceof cq9) {
                    cq9 cq9Var2 = (cq9) L1;
                    cq9Var2.A();
                    cq9Var2.getEditText().setSelection(Math.min(i, cq9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View L12 = om9Var.L1(hm0Var);
                if (L12 instanceof cq9) {
                    cq9 cq9Var3 = (cq9) L12;
                    cq9Var3.A();
                    cq9Var3.getEditText().setSelection(Math.max(0, Math.min(i, cq9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View L13 = om9Var.L1(hm0Var);
                if (L13 instanceof cq9) {
                    cq9 cq9Var4 = (cq9) L13;
                    cq9Var4.A();
                    cq9Var4.getEditText().setSelection(Math.max(0, Math.min(i, cq9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View L14 = om9Var.L1(hm0Var);
                if (L14 instanceof cq9) {
                    cq9 cq9Var5 = (cq9) L14;
                    cq9Var5.A();
                    cq9Var5.getEditText().setSelection(Math.max(0, Math.min(i, cq9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View L15 = om9Var.L1(hm0Var);
                if (L15 instanceof cq9) {
                    cq9 cq9Var6 = (cq9) L15;
                    cq9Var6.A();
                    cq9Var6.getEditText().setSelection(Math.max(0, Math.min(i, cq9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
