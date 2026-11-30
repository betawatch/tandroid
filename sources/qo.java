// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qo implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp b;

    public /* synthetic */ qo(bp bpVar, byte b) {
        this.a = b;
        this.b = bpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        bp bpVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((bpVar.j0 & 1) != 0) {
                    bpVar.j(0);
                }
                if ((bpVar.j0 & TLObject.FLAG_12) != 0) {
                    bpVar.j(lq7.s1);
                }
                bpVar.i0 = false;
                bpVar.j0 = 0;
                break;
            default:
                bpVar.F.showAtLocation(bpVar.E, 55, 0, 0);
                ymc ymcVar = bpVar.H;
                if (ymcVar != null) {
                    ymcVar.b();
                }
                if (bpVar.J && (viewGroup = bpVar.K) != null) {
                    WeakHashMap weakHashMap = hlc.a;
                    if (viewGroup.isLaidOut()) {
                        bpVar.E.setAlpha(0.0f);
                        ymc a = hlc.a(bpVar.E);
                        a.a(1.0f);
                        bpVar.H = a;
                        a.d(new ro(this, b2));
                        break;
                    }
                }
                bpVar.E.setAlpha(1.0f);
                bpVar.E.setVisibility(0);
                break;
        }
    }
}
