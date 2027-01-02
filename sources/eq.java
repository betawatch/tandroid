// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                    pqVar.k(jq7.s1);
                }
                pqVar.l0 = false;
                pqVar.m0 = 0;
                break;
            default:
                pqVar.I.showAtLocation(pqVar.H, 55, 0, 0);
                wrf wrfVar = pqVar.K;
                if (wrfVar != null) {
                    wrfVar.b();
                }
                if (pqVar.M && (viewGroup = pqVar.N) != null) {
                    WeakHashMap weakHashMap = eqf.a;
                    if (viewGroup.isLaidOut()) {
                        pqVar.H.setAlpha(0.0f);
                        wrf a = eqf.a(pqVar.H);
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
