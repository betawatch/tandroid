// default package

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                ((h92) obj).x0();
                break;
            case 1:
                vc7 vc7Var = (vc7) obj;
                if (!vc7Var.w0 && (view2 instanceof EditText)) {
                    nm.x1(vc7Var.V);
                    nm.i3(new gc7(vc7Var, (EditText) view2, z ? (byte) 1 : (byte) 0), 200L);
                    break;
                }
                break;
            case 2:
                ((xo9) obj).J0();
                break;
            case 3:
                mq9 mq9Var = (mq9) obj;
                if (view2 != null && mq9Var.I(view2) != null) {
                    z = true;
                }
                mq9Var.l3 = z;
                if (view2 instanceof do9) {
                    mq9Var.W3 = (do9) view2;
                    break;
                }
                break;
            default:
                ut9 ut9Var = (ut9) obj;
                ut9Var.z();
                wt9 wt9Var = ut9Var.w;
                if (wt9Var != null) {
                    wt9Var.invalidate();
                    break;
                }
                break;
        }
    }
}
