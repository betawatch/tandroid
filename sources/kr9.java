// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class kr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs9 b;
    public final /* synthetic */ nm0 c;

    public /* synthetic */ kr9(fs9 fs9Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = fs9Var;
        this.c = nm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nm0 nm0Var = this.c;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                View L1 = fs9Var.L1(nm0Var);
                if (L1 instanceof bw9) {
                    bw9 bw9Var = (bw9) L1;
                    bw9Var.A();
                    bw9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                fs9Var.i3(nm0Var);
                break;
            case 2:
                fs9Var.i3(nm0Var);
                break;
            case 3:
                fs9Var.j3(nm0Var);
                break;
            case 4:
                fs9Var.i3(nm0Var);
                break;
            default:
                fs9Var.i3(nm0Var);
                break;
        }
    }
}
