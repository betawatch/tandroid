// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m92(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        byte b = this.a;
        boolean z = false;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s92) obj).w0();
                break;
            case 1:
                pc7 pc7Var = (pc7) obj;
                if (!pc7Var.t0 && (view2 instanceof EditText)) {
                    bm.w1(pc7Var.S);
                    bm.g3(new bc7(pc7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((so9) obj).B0();
                break;
            case 3:
                jq9 jq9Var = (jq9) obj;
                if (view2 != null && jq9Var.G(view2) != null) {
                    z = true;
                }
                jq9Var.j3 = z;
                if (view2 instanceof yn9) {
                    jq9Var.U3 = (yn9) view2;
                    break;
                }
                break;
            default:
                rt9 rt9Var = (rt9) obj;
                rt9Var.z();
                tt9 tt9Var = rt9Var.w;
                if (tt9Var != null) {
                    tt9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
