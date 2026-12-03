// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yrb yrbVar = ((o) ((rm5) obj)).Q0;
                if (yrbVar != null && yrbVar.w()) {
                    yrbVar.v();
                    break;
                }
                break;
            default:
                gc4 gc4Var = (gc4) obj;
                float f = gc4Var.T;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < gc4Var.Q; i5++) {
                            if (gc4Var.l(i5)) {
                            }
                        }
                        break;
                    }
                }
                gc4Var.requestLayout();
                break;
        }
    }
}
