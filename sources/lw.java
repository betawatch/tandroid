// default package

import android.view.View;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                fte fteVar = ((l) ((ik5) obj)).T0;
                if (fteVar != null && fteVar.w()) {
                    fteVar.v();
                    break;
                }
                break;
            default:
                ea4 ea4Var = (ea4) obj;
                float f = ea4Var.h0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < ea4Var.e0; i5++) {
                            if (ea4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                ea4Var.requestLayout();
                break;
        }
    }
}
