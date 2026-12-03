// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                    opVar.j(es7.s1);
                }
                opVar.i0 = false;
                opVar.j0 = 0;
                break;
            default:
                opVar.F.showAtLocation(opVar.E, 55, 0, 0);
                bpc bpcVar = opVar.H;
                if (bpcVar != null) {
                    bpcVar.b();
                }
                if (opVar.J && (viewGroup = opVar.K) != null) {
                    WeakHashMap weakHashMap = knc.a;
                    if (viewGroup.isLaidOut()) {
                        opVar.E.setAlpha(0.0f);
                        bpc a = knc.a(opVar.E);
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
