// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx implements View.OnScrollChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                m6c m6cVar = ((o) ((iv5) obj)).T0;
                if (m6cVar != null && m6cVar.w()) {
                    m6cVar.v();
                    break;
                }
                break;
            default:
                xh4 xh4Var = (xh4) obj;
                float f = xh4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < xh4Var.e0; i5++) {
                            if (xh4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                xh4Var.requestLayout();
                break;
        }
    }
}
