// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mtb mtbVar = ((o) ((an5) obj)).Q0;
                if (mtbVar != null && mtbVar.w()) {
                    mtbVar.v();
                    break;
                }
                break;
            default:
                ic4 ic4Var = (ic4) obj;
                float f = ic4Var.d0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < ic4Var.a0; i5++) {
                            if (ic4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                ic4Var.requestLayout();
                break;
        }
    }
}
