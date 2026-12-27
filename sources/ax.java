// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ax(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hod hodVar = ((o) ((xu5) obj)).T0;
                if (hodVar != null && hodVar.w()) {
                    hodVar.v();
                    break;
                }
                break;
            default:
                ph4 ph4Var = (ph4) obj;
                float f = ph4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < ph4Var.e0; i5++) {
                            if (ph4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                ph4Var.requestLayout();
                break;
        }
    }
}
