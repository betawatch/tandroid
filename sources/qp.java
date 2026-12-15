// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qp implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq b;

    public /* synthetic */ qp(bq bqVar, byte b) {
        this.a = b;
        this.b = bqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        bq bqVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((bqVar.j0 & 1) != 0) {
                    bqVar.j(0);
                }
                if ((bqVar.j0 & TLObject.FLAG_12) != 0) {
                    bqVar.j(ov7.s1);
                }
                bqVar.i0 = false;
                bqVar.j0 = 0;
                break;
            default:
                bqVar.F.showAtLocation(bqVar.E, 55, 0, 0);
                zsc zscVar = bqVar.H;
                if (zscVar != null) {
                    zscVar.b();
                }
                if (bqVar.J && (viewGroup = bqVar.K) != null) {
                    WeakHashMap weakHashMap = jrc.a;
                    if (viewGroup.isLaidOut()) {
                        bqVar.E.setAlpha(0.0f);
                        zsc a = jrc.a(bqVar.E);
                        a.a(1.0f);
                        bqVar.H = a;
                        a.d(new rp(this, b2));
                        break;
                    }
                }
                bqVar.E.setAlpha(1.0f);
                bqVar.E.setVisibility(0);
                break;
        }
    }
}
