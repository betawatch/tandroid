// default package

import android.view.View;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                yje yjeVar = ((l) ((mp5) obj)).T0;
                if (yjeVar != null && yjeVar.w()) {
                    yjeVar.v();
                    break;
                }
                break;
            default:
                yd4 yd4Var = (yd4) obj;
                float f = yd4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < yd4Var.e0; i5++) {
                            if (yd4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                yd4Var.requestLayout();
                break;
        }
    }
}
