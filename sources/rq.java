// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rq implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr b;

    public /* synthetic */ rq(cr crVar, byte b) {
        this.a = b;
        this.b = crVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        cr crVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((crVar.m0 & 1) != 0) {
                    crVar.j(0);
                }
                if ((crVar.m0 & TLObject.FLAG_12) != 0) {
                    crVar.j(v28.s1);
                }
                crVar.l0 = false;
                crVar.m0 = 0;
                break;
            default:
                crVar.I.showAtLocation(crVar.H, 55, 0, 0);
                s4d s4dVar = crVar.K;
                if (s4dVar != null) {
                    s4dVar.b();
                }
                if (crVar.M && (viewGroup = crVar.N) != null) {
                    WeakHashMap weakHashMap = b3d.a;
                    if (viewGroup.isLaidOut()) {
                        crVar.H.setAlpha(0.0f);
                        s4d a = b3d.a(crVar.H);
                        a.a(1.0f);
                        crVar.K = a;
                        a.d(new sq(this, b2));
                        break;
                    }
                }
                crVar.H.setAlpha(1.0f);
                crVar.H.setVisibility(0);
                break;
        }
    }
}
