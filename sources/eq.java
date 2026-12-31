// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class eq implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq b;

    public /* synthetic */ eq(pq pqVar, byte b) {
        this.a = b;
        this.b = pqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        pq pqVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((pqVar.m0 & 1) != 0) {
                    pqVar.k(0);
                }
                if ((pqVar.m0 & TLObject.FLAG_12) != 0) {
                    pqVar.k(ws7.s1);
                }
                pqVar.l0 = false;
                pqVar.m0 = 0;
                break;
            default:
                pqVar.I.showAtLocation(pqVar.H, 55, 0, 0);
                yrf yrfVar = pqVar.K;
                if (yrfVar != null) {
                    yrfVar.b();
                }
                if (pqVar.M && (viewGroup = pqVar.N) != null) {
                    WeakHashMap weakHashMap = fqf.a;
                    if (viewGroup.isLaidOut()) {
                        pqVar.H.setAlpha(0.0f);
                        yrf a = fqf.a(pqVar.H);
                        a.a(1.0f);
                        pqVar.K = a;
                        a.d(new fq(this, b2));
                        break;
                    }
                }
                pqVar.H.setAlpha(1.0f);
                pqVar.H.setVisibility(0);
                break;
        }
    }
}
