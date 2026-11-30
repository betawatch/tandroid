// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                ypb ypbVar = ((o) ((al5) obj)).Q0;
                if (ypbVar != null && ypbVar.w()) {
                    ypbVar.v();
                    break;
                }
                break;
            default:
                ra4 ra4Var = (ra4) obj;
                float f = ra4Var.S;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < ra4Var.P; i5++) {
                            if (ra4Var.j(i5)) {
                            }
                        }
                        break;
                    }
                }
                ra4Var.requestLayout();
                break;
        }
    }
}
