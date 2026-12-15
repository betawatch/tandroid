// default package

import android.view.View;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                jwb jwbVar = ((o) ((jp5) obj)).Q0;
                if (jwbVar != null && jwbVar.w()) {
                    jwbVar.v();
                    break;
                }
                break;
            default:
                fd4 fd4Var = (fd4) obj;
                float f = fd4Var.d0;
                if (f <= 0.0f || f >= 1.0f) {
                    if (f >= 1.0f) {
                        for (int i5 = 0; i5 < fd4Var.a0; i5++) {
                            if (fd4Var.p(i5)) {
                            }
                        }
                        break;
                    }
                }
                fd4Var.requestLayout();
                break;
        }
    }
}
