// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                erb erbVar = ((o) ((yl5) obj)).Q0;
                if (erbVar != null && erbVar.w()) {
                    erbVar.v();
                    break;
                }
                break;
            default:
                nb4 nb4Var = (nb4) obj;
                float f = nb4Var.S;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < nb4Var.P; i5++) {
                            if (nb4Var.j(i5)) {
                            }
                        }
                        break;
                    }
                }
                nb4Var.requestLayout();
                break;
        }
    }
}
