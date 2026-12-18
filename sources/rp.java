// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rp implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq b;

    public /* synthetic */ rp(cq cqVar, byte b) {
        this.a = b;
        this.b = cqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        cq cqVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((cqVar.m0 & 1) != 0) {
                    cqVar.j(0);
                }
                if ((cqVar.m0 & TLObject.FLAG_12) != 0) {
                    cqVar.j(v18.s1);
                }
                cqVar.l0 = false;
                cqVar.m0 = 0;
                break;
            default:
                cqVar.I.showAtLocation(cqVar.H, 55, 0, 0);
                t3d t3dVar = cqVar.K;
                if (t3dVar != null) {
                    t3dVar.b();
                }
                if (cqVar.M && (viewGroup = cqVar.N) != null) {
                    WeakHashMap weakHashMap = c2d.a;
                    if (viewGroup.isLaidOut()) {
                        cqVar.H.setAlpha(0.0f);
                        t3d a = c2d.a(cqVar.H);
                        a.a(1.0f);
                        cqVar.K = a;
                        a.d(new sp(this, b2));
                        break;
                    }
                }
                cqVar.H.setAlpha(1.0f);
                cqVar.H.setVisibility(0);
                break;
        }
    }
}
