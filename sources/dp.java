// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dp implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op b;

    public /* synthetic */ dp(op opVar, byte b) {
        this.a = b;
        this.b = opVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        op opVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((opVar.j0 & 1) != 0) {
                    opVar.j(0);
                }
                if ((opVar.j0 & TLObject.FLAG_12) != 0) {
                    opVar.j(rt7.s1);
                }
                opVar.i0 = false;
                opVar.j0 = 0;
                break;
            default:
                opVar.F.showAtLocation(opVar.E, 55, 0, 0);
                qqc qqcVar = opVar.H;
                if (qqcVar != null) {
                    qqcVar.b();
                }
                if (opVar.J && (viewGroup = opVar.K) != null) {
                    WeakHashMap weakHashMap = zoc.a;
                    if (viewGroup.isLaidOut()) {
                        opVar.E.setAlpha(0.0f);
                        qqc a = zoc.a(opVar.E);
                        a.a(1.0f);
                        opVar.H = a;
                        a.d(new ep(this, b2));
                        break;
                    }
                }
                opVar.E.setAlpha(1.0f);
                opVar.E.setVisibility(0);
                break;
        }
    }
}
