// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ip implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp b;

    public /* synthetic */ ip(tp tpVar, byte b) {
        this.a = b;
        this.b = tpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        tp tpVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((tpVar.j0 & 1) != 0) {
                    tpVar.j(0);
                }
                if ((tpVar.j0 & TLObject.FLAG_12) != 0) {
                    tpVar.j(yt7.s1);
                }
                tpVar.i0 = false;
                tpVar.j0 = 0;
                break;
            default:
                tpVar.F.showAtLocation(tpVar.E, 55, 0, 0);
                xqc xqcVar = tpVar.H;
                if (xqcVar != null) {
                    xqcVar.b();
                }
                if (tpVar.J && (viewGroup = tpVar.K) != null) {
                    WeakHashMap weakHashMap = gpc.a;
                    if (viewGroup.isLaidOut()) {
                        tpVar.E.setAlpha(0.0f);
                        xqc a = gpc.a(tpVar.E);
                        a.a(1.0f);
                        tpVar.H = a;
                        a.d(new jp(this, b2));
                        break;
                    }
                }
                tpVar.E.setAlpha(1.0f);
                tpVar.E.setVisibility(0);
                break;
        }
    }
}
