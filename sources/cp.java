// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                    npVar.j(es7.s1);
                }
                npVar.i0 = false;
                npVar.j0 = 0;
                break;
            default:
                npVar.F.showAtLocation(npVar.E, 55, 0, 0);
                bpc bpcVar = npVar.H;
                if (bpcVar != null) {
                    bpcVar.b();
                }
                if (npVar.J && (viewGroup = npVar.K) != null) {
                    WeakHashMap weakHashMap = knc.a;
                    if (viewGroup.isLaidOut()) {
                        npVar.E.setAlpha(0.0f);
                        bpc a = knc.a(npVar.E);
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
