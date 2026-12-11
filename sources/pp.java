// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pp implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aq b;

    public /* synthetic */ pp(aq aqVar, byte b) {
        this.a = b;
        this.b = aqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        aq aqVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((aqVar.j0 & 1) != 0) {
                    aqVar.j(0);
                }
                if ((aqVar.j0 & TLObject.FLAG_12) != 0) {
                    aqVar.j(ru7.s1);
                }
                aqVar.i0 = false;
                aqVar.j0 = 0;
                break;
            default:
                aqVar.F.showAtLocation(aqVar.E, 55, 0, 0);
                grc grcVar = aqVar.H;
                if (grcVar != null) {
                    grcVar.b();
                }
                if (aqVar.J && (viewGroup = aqVar.K) != null) {
                    WeakHashMap weakHashMap = qpc.a;
                    if (viewGroup.isLaidOut()) {
                        aqVar.E.setAlpha(0.0f);
                        grc a = qpc.a(aqVar.E);
                        a.a(1.0f);
                        aqVar.H = a;
                        a.d(new qp(this, b2));
                        break;
                    }
                }
                aqVar.E.setAlpha(1.0f);
                aqVar.E.setVisibility(0);
                break;
        }
    }
}
