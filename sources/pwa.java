// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rwa b;

    public /* synthetic */ pwa(rwa rwaVar, byte b) {
        this.a = b;
        this.b = rwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rwa rwaVar = this.b;
        switch (b) {
            case 0:
                if (rwaVar.j.isEmpty()) {
                    rwaVar.i = true;
                    rwa.n = null;
                    qwa qwaVar = rwaVar.f;
                    if (qwaVar != null) {
                        qwaVar.a = false;
                        rwaVar.f = null;
                    }
                    rwaVar.d.removeView(rwaVar.e);
                    if (rwaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) rwaVar.d.getParent()).removeView(rwaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = rwaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
