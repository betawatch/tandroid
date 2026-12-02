// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zrb zrbVar = ((o) ((sm5) obj)).Q0;
                if (zrbVar != null && zrbVar.w()) {
                    zrbVar.v();
                    break;
                }
                break;
            default:
                hc4 hc4Var = (hc4) obj;
                float f = hc4Var.T;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < hc4Var.Q; i5++) {
                            if (hc4Var.l(i5)) {
                            }
                        }
                        break;
                    }
                }
                hc4Var.requestLayout();
                break;
        }
    }
}
