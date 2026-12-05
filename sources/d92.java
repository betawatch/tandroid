// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d92 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d92(Object obj, byte b) {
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
                ((j92) obj).w0();
                break;
            case 1:
                eb7 eb7Var = (eb7) obj;
                if (!eb7Var.t0 && (view2 instanceof EditText)) {
                    pl.v1(eb7Var.S);
                    pl.f3(new qa7(eb7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((nn9) obj).B0();
                break;
            case 3:
                dp9 dp9Var = (dp9) obj;
                if (view2 != null && dp9Var.G(view2) != null) {
                    z = true;
                }
                dp9Var.i3 = z;
                if (view2 instanceof tm9) {
                    dp9Var.T3 = (tm9) view2;
                    break;
                }
                break;
            default:
                ls9 ls9Var = (ls9) obj;
                ls9Var.z();
                ns9 ns9Var = ls9Var.w;
                if (ns9Var != null) {
                    ns9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
