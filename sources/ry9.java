// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ry9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz9 b;
    public final /* synthetic */ jn0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ ry9(uz9 uz9Var, jn0 jn0Var, int i, byte b) {
        this.a = b;
        this.b = uz9Var;
        this.c = jn0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View L1;
        byte b = this.a;
        int i = this.d;
        jn0 jn0Var = this.c;
        uz9 uz9Var = this.b;
        switch (b) {
            case 0:
                L1 = jn0Var != null ? uz9Var.L1(jn0Var) : null;
                if (L1 instanceof p3a) {
                    p3a p3aVar = (p3a) L1;
                    p3aVar.A();
                    p3aVar.getEditText().setSelection(Math.min(i, p3aVar.getEditText().length()));
                    break;
                }
                break;
            case 1:
                L1 = jn0Var != null ? uz9Var.L1(jn0Var) : null;
                if (L1 instanceof p3a) {
                    p3a p3aVar2 = (p3a) L1;
                    p3aVar2.A();
                    p3aVar2.getEditText().setSelection(Math.min(i, p3aVar2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View L12 = uz9Var.L1(jn0Var);
                if (L12 instanceof p3a) {
                    p3a p3aVar3 = (p3a) L12;
                    p3aVar3.A();
                    p3aVar3.getEditText().setSelection(Math.max(0, Math.min(i, p3aVar3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View L13 = uz9Var.L1(jn0Var);
                if (L13 instanceof p3a) {
                    p3a p3aVar4 = (p3a) L13;
                    p3aVar4.A();
                    p3aVar4.getEditText().setSelection(Math.max(0, Math.min(i, p3aVar4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View L14 = uz9Var.L1(jn0Var);
                if (L14 instanceof p3a) {
                    p3a p3aVar5 = (p3a) L14;
                    p3aVar5.A();
                    p3aVar5.getEditText().setSelection(Math.max(0, Math.min(i, p3aVar5.getEditText().length())));
                    break;
                }
                break;
            default:
                View L15 = uz9Var.L1(jn0Var);
                if (L15 instanceof p3a) {
                    p3a p3aVar6 = (p3a) L15;
                    p3aVar6.A();
                    p3aVar6.getEditText().setSelection(Math.max(0, Math.min(i, p3aVar6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
