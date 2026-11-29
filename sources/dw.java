// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dw implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cpb cpbVar = ((o) ((rk5) obj)).Q0;
                if (cpbVar != null && cpbVar.w()) {
                    cpbVar.v();
                    break;
                }
                break;
            default:
                ya4 ya4Var = (ya4) obj;
                float f = ya4Var.R;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < ya4Var.O; i5++) {
                            if (ya4Var.i(i5)) {
                            }
                        }
                        break;
                    }
                }
                ya4Var.requestLayout();
                break;
        }
    }
}
