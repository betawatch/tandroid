// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb8 implements te, qk, q79, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb8 b;

    public /* synthetic */ pb8(wb8 wb8Var, byte b) {
        this.a = b;
        this.b = wb8Var;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        wb8 wb8Var = this.b;
        if (wb8Var.c0) {
            wb8Var.l0(view, wb8Var.N.e.get(i));
            return true;
        }
        if (!(view instanceof qa8)) {
            return false;
        }
        d99 d99Var = wb8Var.Z;
        boolean z = !((qa8) view).d();
        wb8Var.b0 = z;
        d99Var.d(i, view, z);
        return false;
    }

    @Override // m8
    public final void p(KeyEvent keyEvent) {
        wb8 wb8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (wb8Var = this.b).q0) != null && o8Var.isShowing()) {
            wb8Var.q0.d(true);
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        wb8 wb8Var = this.b;
        vb8 vb8Var = wb8Var.x0;
        if (vb8Var != null) {
            vb8Var.k();
        } else {
            wb8Var.i0();
        }
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        wb8 wb8Var = this.b;
        switch (b) {
            case 1:
                wb8Var.r0(i, z);
                break;
            default:
                wb8Var.r0(i, z);
                break;
        }
    }
}
