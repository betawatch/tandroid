// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bbd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cbd b;

    public /* synthetic */ bbd(cbd cbdVar, byte b) {
        this.a = b;
        this.b = cbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tad a;
        byte b = this.a;
        cbd cbdVar = this.b;
        switch (b) {
            case 0:
                if (cbdVar.w != 0) {
                    cbdVar.i(false);
                    break;
                }
                break;
            default:
                int i = cbdVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    cbdVar.H = i2;
                    if (i2 == 0) {
                        if (cbdVar.I) {
                            a = cbdVar.r;
                        } else {
                            View view = cbdVar.F;
                            RectF rectF = r9d.e;
                            WeakHashMap weakHashMap = zoc.a;
                            a = r9d.a(soc.a(view), view, view.getRootView());
                        }
                        cbdVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
