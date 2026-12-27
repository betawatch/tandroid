// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy9 b;
    public final /* synthetic */ jn0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ sx9(uy9 uy9Var, jn0 jn0Var, int i, byte b) {
        this.a = b;
        this.b = uy9Var;
        this.c = jn0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View L1;
        byte b = this.a;
        int i = this.d;
        jn0 jn0Var = this.c;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                L1 = jn0Var != null ? uy9Var.L1(jn0Var) : null;
                if (L1 instanceof q2a) {
                    q2a q2aVar = (q2a) L1;
                    q2aVar.A();
                    q2aVar.getEditText().setSelection(Math.min(i, q2aVar.getEditText().length()));
                    break;
                }
                break;
            case 1:
                L1 = jn0Var != null ? uy9Var.L1(jn0Var) : null;
                if (L1 instanceof q2a) {
                    q2a q2aVar2 = (q2a) L1;
                    q2aVar2.A();
                    q2aVar2.getEditText().setSelection(Math.min(i, q2aVar2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View L12 = uy9Var.L1(jn0Var);
                if (L12 instanceof q2a) {
                    q2a q2aVar3 = (q2a) L12;
                    q2aVar3.A();
                    q2aVar3.getEditText().setSelection(Math.max(0, Math.min(i, q2aVar3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View L13 = uy9Var.L1(jn0Var);
                if (L13 instanceof q2a) {
                    q2a q2aVar4 = (q2a) L13;
                    q2aVar4.A();
                    q2aVar4.getEditText().setSelection(Math.max(0, Math.min(i, q2aVar4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View L14 = uy9Var.L1(jn0Var);
                if (L14 instanceof q2a) {
                    q2a q2aVar5 = (q2a) L14;
                    q2aVar5.A();
                    q2aVar5.getEditText().setSelection(Math.max(0, Math.min(i, q2aVar5.getEditText().length())));
                    break;
                }
                break;
            default:
                View L15 = uy9Var.L1(jn0Var);
                if (L15 instanceof q2a) {
                    q2a q2aVar6 = (q2a) L15;
                    q2aVar6.A();
                    q2aVar6.getEditText().setSelection(Math.max(0, Math.min(i, q2aVar6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
