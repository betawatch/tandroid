// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qob qobVar = ((o) ((wj5) obj)).Q0;
                if (qobVar != null && qobVar.w()) {
                    qobVar.v();
                    break;
                }
                break;
            default:
                la4 la4Var = (la4) obj;
                float f = la4Var.S;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < la4Var.P; i5++) {
                            if (la4Var.j(i5)) {
                            }
                        }
                        break;
                    }
                }
                la4Var.requestLayout();
                break;
        }
    }
}
