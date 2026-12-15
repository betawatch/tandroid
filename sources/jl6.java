// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm6 b;

    public /* synthetic */ jl6(vm6 vm6Var, byte b) {
        this.a = b;
        this.b = vm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vm6 vm6Var = this.b;
        switch (b) {
            case 0:
                vm6Var.N.m();
                break;
            case 1:
                vm6Var.O = null;
                vm6Var.P = null;
                vm6Var.o(true);
                vm6Var.e.n(null, null, vm6Var.f, null);
                oj1 oj1Var = vm6Var.n;
                ab9 ab9Var = vm6Var.K;
                oj1Var.setAnimation(ab9Var);
                ab9Var.I(0);
                vm6Var.M = true;
                break;
            case 2:
                vm6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = vm6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    bm.H3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}
