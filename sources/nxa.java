// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pxa b;

    public /* synthetic */ nxa(pxa pxaVar, byte b) {
        this.a = b;
        this.b = pxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pxa pxaVar = this.b;
        switch (b) {
            case 0:
                if (pxaVar.j.isEmpty()) {
                    pxaVar.i = true;
                    pxa.n = null;
                    oxa oxaVar = pxaVar.f;
                    if (oxaVar != null) {
                        oxaVar.a = false;
                        pxaVar.f = null;
                    }
                    pxaVar.d.removeView(pxaVar.e);
                    if (pxaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) pxaVar.d.getParent()).removeView(pxaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = pxaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
