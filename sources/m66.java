// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m66 implements m8, te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s66 b;

    public /* synthetic */ m66(s66 s66Var, byte b) {
        this.a = b;
        this.b = s66Var;
    }

    @Override // m8
    public final void p(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            s66 s66Var = this.b;
            if (s66Var.s.isShowing()) {
                s66Var.s.d(true);
            }
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        s66 s66Var = this.b;
        switch (b) {
            case 1:
                r66 r66Var = s66Var.r;
                if (r66Var != null) {
                    r66Var.s();
                    break;
                }
                break;
            default:
                r66 r66Var2 = s66Var.r;
                if (r66Var2 != null) {
                    r66Var2.Q();
                    break;
                }
                break;
        }
    }
}
