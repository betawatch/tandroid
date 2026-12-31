// default package

import android.view.View;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ate ateVar = ((l) ((gm5) obj)).T0;
                if (ateVar != null && ateVar.w()) {
                    ateVar.v();
                    break;
                }
                break;
            default:
                xb4 xb4Var = (xb4) obj;
                float f = xb4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < xb4Var.e0; i5++) {
                            if (xb4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                xb4Var.requestLayout();
                break;
        }
    }
}
