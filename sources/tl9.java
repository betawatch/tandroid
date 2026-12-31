// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class tl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om9 b;
    public final /* synthetic */ hm0 c;

    public /* synthetic */ tl9(om9 om9Var, hm0 hm0Var, byte b) {
        this.a = b;
        this.b = om9Var;
        this.c = hm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hm0 hm0Var = this.c;
        om9 om9Var = this.b;
        switch (b) {
            case 0:
                View L1 = om9Var.L1(hm0Var);
                if (L1 instanceof cq9) {
                    cq9 cq9Var = (cq9) L1;
                    cq9Var.A();
                    cq9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                om9Var.i3(hm0Var);
                break;
            case 2:
                om9Var.i3(hm0Var);
                break;
            case 3:
                om9Var.j3(hm0Var);
                break;
            case 4:
                om9Var.i3(hm0Var);
                break;
            default:
                om9Var.i3(hm0Var);
                break;
        }
    }
}
