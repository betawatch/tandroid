// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cq implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq b;

    public /* synthetic */ cq(nq nqVar, byte b) {
        this.a = b;
        this.b = nqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        nq nqVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((nqVar.m0 & 1) != 0) {
                    nqVar.k(0);
                }
                if ((nqVar.m0 & TLObject.FLAG_12) != 0) {
                    nqVar.k(yv7.s1);
                }
                nqVar.l0 = false;
                nqVar.m0 = 0;
                break;
            default:
                nqVar.I.showAtLocation(nqVar.H, 55, 0, 0);
                xff xffVar = nqVar.K;
                if (xffVar != null) {
                    xffVar.b();
                }
                if (nqVar.M && (viewGroup = nqVar.N) != null) {
                    WeakHashMap weakHashMap = fef.a;
                    if (viewGroup.isLaidOut()) {
                        nqVar.H.setAlpha(0.0f);
                        xff a = fef.a(nqVar.H);
                        a.a(1.0f);
                        nqVar.K = a;
                        a.d(new dq(this, b2));
                        break;
                    }
                }
                nqVar.H.setAlpha(1.0f);
                nqVar.H.setVisibility(0);
                break;
        }
    }
}
