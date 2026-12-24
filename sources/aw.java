// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                qyb qybVar = ((o) ((up5) obj)).Q0;
                if (qybVar != null && qybVar.w()) {
                    qybVar.v();
                    break;
                }
                break;
            default:
                cd4 cd4Var = (cd4) obj;
                float f = cd4Var.e0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < cd4Var.b0; i5++) {
                            if (cd4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                cd4Var.requestLayout();
                break;
        }
    }
}
