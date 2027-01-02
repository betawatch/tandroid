// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv5 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv5 b;

    public /* synthetic */ hv5(uv5 uv5Var, byte b) {
        this.a = b;
        this.b = uv5Var;
    }

    @Override // m8
    public final void p(KeyEvent keyEvent) {
        nv5 nv5Var;
        nv5 nv5Var2;
        byte b = this.a;
        uv5 uv5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (nv5Var = uv5Var.m) != null && nv5Var.isShowing()) {
                    uv5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (nv5Var2 = uv5Var.m) != null && nv5Var2.isShowing()) {
                    uv5Var.v();
                    break;
                }
                break;
        }
    }
}
