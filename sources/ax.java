// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                qpd qpdVar = ((o) ((zu5) obj)).T0;
                if (qpdVar != null && qpdVar.w()) {
                    qpdVar.v();
                    break;
                }
                break;
            default:
                qh4 qh4Var = (qh4) obj;
                float f = qh4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < qh4Var.e0; i5++) {
                            if (qh4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                qh4Var.requestLayout();
                break;
        }
    }
}
