// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                    bqVar.j(sv7.s1);
                }
                bqVar.i0 = false;
                bqVar.j0 = 0;
                break;
            default:
                bqVar.F.showAtLocation(bqVar.E, 55, 0, 0);
                jtc jtcVar = bqVar.H;
                if (jtcVar != null) {
                    jtcVar.b();
                }
                if (bqVar.J && (viewGroup = bqVar.K) != null) {
                    WeakHashMap weakHashMap = trc.a;
                    if (viewGroup.isLaidOut()) {
                        bqVar.E.setAlpha(0.0f);
                        jtc a = trc.a(bqVar.E);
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
