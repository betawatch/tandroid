// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class uz7 implements m8, tjf {
    public final /* synthetic */ q08 a;

    public /* synthetic */ uz7(q08 q08Var) {
        this.a = q08Var;
    }

    @Override // tjf
    public final void h(Object obj, dsb dsbVar, Boolean bool) {
        q08 q08Var = this.a;
        q08Var.V1 = true;
        k08 e0 = q08Var.e0(dsbVar, obj);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        q08Var.U(e0);
    }

    @Override // m8
    public final void p(KeyEvent keyEvent) {
        q08 q08Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (q08Var = this.a).n1) != null && o8Var.isShowing()) {
            q08Var.n1.d(true);
        }
    }
}
