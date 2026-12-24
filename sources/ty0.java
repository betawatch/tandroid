// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty0 implements h6b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ty0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // h6b
    public final void Q(int i, boolean z) {
        tu6 tu6Var;
        gf8 gf8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jz0 jz0Var = ((sz0) obj).x;
                if (i > cn.M(20.0f)) {
                    jz0Var.d(jz0Var.getTopActionBarOffsetY() + (-jz0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                ev6 ev6Var = (ev6) obj;
                if (i > cn.M(20.0f) && ev6Var.H1()) {
                    cn.x1(ev6Var.fragmentView);
                }
                if (i <= cn.M(20.0f) && (tu6Var = ev6Var.X) != null) {
                    tu6Var.run();
                    ev6Var.X = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= cn.M(20.0f) && (gf8Var = passcodeActivity.X) != null) {
                    gf8Var.run();
                    passcodeActivity.X = null;
                    break;
                }
                break;
            default:
                pid pidVar = (pid) obj;
                if (i <= cn.M(20.0f)) {
                    i = 0;
                }
                pidVar.n = i;
                pidVar.onInsets(pidVar.r, pidVar.s, pidVar.w, pidVar.x);
                break;
        }
    }
}
