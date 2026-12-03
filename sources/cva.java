// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eva b;

    public /* synthetic */ cva(eva evaVar, byte b) {
        this.a = b;
        this.b = evaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eva evaVar = this.b;
        switch (b) {
            case 0:
                if (evaVar.j.isEmpty()) {
                    evaVar.i = true;
                    eva.n = null;
                    dva dvaVar = evaVar.f;
                    if (dvaVar != null) {
                        dvaVar.a = false;
                        evaVar.f = null;
                    }
                    evaVar.d.removeView(evaVar.e);
                    if (evaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) evaVar.d.getParent()).removeView(evaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = evaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
