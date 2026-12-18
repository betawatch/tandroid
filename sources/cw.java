// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cw implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                k4c k4cVar = ((o) ((bu5) obj)).T0;
                if (k4cVar != null && k4cVar.w()) {
                    k4cVar.v();
                    break;
                }
                break;
            default:
                tg4 tg4Var = (tg4) obj;
                float f = tg4Var.g0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < tg4Var.d0; i5++) {
                            if (tg4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                tg4Var.requestLayout();
                break;
        }
    }
}
