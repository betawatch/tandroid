// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dva b;

    public /* synthetic */ bva(dva dvaVar, byte b) {
        this.a = b;
        this.b = dvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dva dvaVar = this.b;
        switch (b) {
            case 0:
                if (dvaVar.j.isEmpty()) {
                    dvaVar.i = true;
                    dva.n = null;
                    cva cvaVar = dvaVar.f;
                    if (cvaVar != null) {
                        cvaVar.a = false;
                        dvaVar.f = null;
                    }
                    dvaVar.d.removeView(dvaVar.e);
                    if (dvaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) dvaVar.d.getParent()).removeView(dvaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = dvaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
