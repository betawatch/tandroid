// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class po implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap b;

    public /* synthetic */ po(ap apVar, byte b) {
        this.a = b;
        this.b = apVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        ap apVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((apVar.j0 & 1) != 0) {
                    apVar.j(0);
                }
                if ((apVar.j0 & TLObject.FLAG_12) != 0) {
                    apVar.j(nr7.s1);
                }
                apVar.i0 = false;
                apVar.j0 = 0;
                break;
            default:
                apVar.F.showAtLocation(apVar.E, 55, 0, 0);
                coc cocVar = apVar.H;
                if (cocVar != null) {
                    cocVar.b();
                }
                if (apVar.J && (viewGroup = apVar.K) != null) {
                    WeakHashMap weakHashMap = lmc.a;
                    if (viewGroup.isLaidOut()) {
                        apVar.E.setAlpha(0.0f);
                        coc a = lmc.a(apVar.E);
                        a.a(1.0f);
                        apVar.H = a;
                        a.d(new qo(this, b2));
                        break;
                    }
                }
                apVar.E.setAlpha(1.0f);
                apVar.E.setVisibility(0);
                break;
        }
    }
}
