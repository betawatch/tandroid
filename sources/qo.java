// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                    bpVar.j(ep7.s1);
                }
                bpVar.i0 = false;
                bpVar.j0 = 0;
                break;
            default:
                bpVar.F.showAtLocation(bpVar.E, 55, 0, 0);
                qlc qlcVar = bpVar.H;
                if (qlcVar != null) {
                    qlcVar.b();
                }
                if (bpVar.J && (viewGroup = bpVar.K) != null) {
                    WeakHashMap weakHashMap = zjc.a;
                    if (viewGroup.isLaidOut()) {
                        bpVar.E.setAlpha(0.0f);
                        qlc a = zjc.a(bpVar.E);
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
