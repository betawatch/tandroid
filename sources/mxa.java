// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oxa b;

    public /* synthetic */ mxa(oxa oxaVar, byte b) {
        this.a = b;
        this.b = oxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oxa oxaVar = this.b;
        switch (b) {
            case 0:
                if (oxaVar.j.isEmpty()) {
                    oxaVar.i = true;
                    oxa.n = null;
                    nxa nxaVar = oxaVar.f;
                    if (nxaVar != null) {
                        nxaVar.a = false;
                        oxaVar.f = null;
                    }
                    oxaVar.d.removeView(oxaVar.e);
                    if (oxaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) oxaVar.d.getParent()).removeView(oxaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = oxaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
