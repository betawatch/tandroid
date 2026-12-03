// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cp implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np b;

    public /* synthetic */ cp(np npVar, byte b) {
        this.a = b;
        this.b = npVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        np npVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((npVar.j0 & 1) != 0) {
                    npVar.j(0);
                }
                if ((npVar.j0 & TLObject.FLAG_12) != 0) {
                    npVar.j(ds7.s1);
                }
                npVar.i0 = false;
                npVar.j0 = 0;
                break;
            default:
                npVar.F.showAtLocation(npVar.E, 55, 0, 0);
                apc apcVar = npVar.H;
                if (apcVar != null) {
                    apcVar.b();
                }
                if (npVar.J && (viewGroup = npVar.K) != null) {
                    WeakHashMap weakHashMap = jnc.a;
                    if (viewGroup.isLaidOut()) {
                        npVar.E.setAlpha(0.0f);
                        apc a = jnc.a(npVar.E);
                        a.a(1.0f);
                        npVar.H = a;
                        a.d(new dp(this, b2));
                        break;
                    }
                }
                npVar.E.setAlpha(1.0f);
                npVar.E.setVisibility(0);
                break;
        }
    }
}
