// default package

import android.view.View;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                che cheVar = ((l) ((kp5) obj)).T0;
                if (cheVar != null && cheVar.w()) {
                    cheVar.v();
                    break;
                }
                break;
            default:
                xd4 xd4Var = (xd4) obj;
                float f = xd4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < xd4Var.e0; i5++) {
                            if (xd4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                xd4Var.requestLayout();
                break;
        }
    }
}
