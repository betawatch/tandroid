// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx0 implements bqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bqa
    public final void P(int i, boolean z) {
        jl6 jl6Var;
        p48 p48Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tx0 tx0Var = ((cy0) obj).x;
                if (i > pm.M(20.0f)) {
                    tx0Var.d(tx0Var.getTopActionBarOffsetY() + (-tx0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                tl6 tl6Var = (tl6) obj;
                if (i > pm.M(20.0f) && tl6Var.H1()) {
                    pm.x1(tl6Var.fragmentView);
                }
                if (i <= pm.M(20.0f) && (jl6Var = tl6Var.X) != null) {
                    jl6Var.run();
                    tl6Var.X = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= pm.M(20.0f) && (p48Var = passcodeActivity.X) != null) {
                    p48Var.run();
                    passcodeActivity.X = null;
                    break;
                }
                break;
            default:
                x3g x3gVar = (x3g) obj;
                if (i <= pm.M(20.0f)) {
                    i = 0;
                }
                x3gVar.n = i;
                x3gVar.onInsets(x3gVar.r, x3gVar.s, x3gVar.w, x3gVar.x);
                break;
        }
    }
}
