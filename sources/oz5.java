// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz5 implements m8, tjf {
    public final /* synthetic */ g06 a;

    public /* synthetic */ oz5(g06 g06Var) {
        this.a = g06Var;
    }

    @Override // tjf
    public final void h(Object obj, dsb dsbVar, Boolean bool) {
        xz5 Y = this.a.Y(obj, dsbVar, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void p(KeyEvent keyEvent) {
        g06 g06Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (g06Var = this.a).w1) != null && o8Var.isShowing()) {
            g06Var.w1.d(true);
        }
    }
}
