// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fwb fwbVar = ((o) ((gp5) obj)).Q0;
                if (fwbVar != null && fwbVar.w()) {
                    fwbVar.v();
                    break;
                }
                break;
            default:
                ed4 ed4Var = (ed4) obj;
                float f = ed4Var.d0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < ed4Var.a0; i5++) {
                            if (ed4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                ed4Var.requestLayout();
                break;
        }
    }
}
