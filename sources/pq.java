// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pq implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ar b;

    public /* synthetic */ pq(ar arVar, byte b) {
        this.a = b;
        this.b = arVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        ar arVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((arVar.m0 & 1) != 0) {
                    arVar.j(0);
                }
                if ((arVar.m0 & TLObject.FLAG_12) != 0) {
                    arVar.j(q28.s1);
                }
                arVar.l0 = false;
                arVar.m0 = 0;
                break;
            default:
                arVar.I.showAtLocation(arVar.H, 55, 0, 0);
                une uneVar = arVar.K;
                if (uneVar != null) {
                    uneVar.b();
                }
                if (arVar.M && (viewGroup = arVar.N) != null) {
                    WeakHashMap weakHashMap = dme.a;
                    if (viewGroup.isLaidOut()) {
                        arVar.H.setAlpha(0.0f);
                        une a = dme.a(arVar.H);
                        a.a(1.0f);
                        arVar.K = a;
                        a.d(new qq(this, b2));
                        break;
                    }
                }
                arVar.H.setAlpha(1.0f);
                arVar.H.setVisibility(0);
                break;
        }
    }
}
