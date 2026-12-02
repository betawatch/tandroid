// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                grb grbVar = ((o) ((xl5) obj)).Q0;
                if (grbVar != null && grbVar.w()) {
                    grbVar.v();
                    break;
                }
                break;
            default:
                mb4 mb4Var = (mb4) obj;
                float f = mb4Var.S;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < mb4Var.P; i5++) {
                            if (mb4Var.j(i5)) {
                            }
                        }
                        break;
                    }
                }
                mb4Var.requestLayout();
                break;
        }
    }
}
