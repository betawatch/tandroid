// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class psa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rsa b;

    public /* synthetic */ psa(rsa rsaVar, byte b) {
        this.a = b;
        this.b = rsaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                if (rsaVar.j.isEmpty()) {
                    rsaVar.i = true;
                    rsa.n = null;
                    qsa qsaVar = rsaVar.f;
                    if (qsaVar != null) {
                        qsaVar.a = false;
                        rsaVar.f = null;
                    }
                    rsaVar.d.removeView(rsaVar.e);
                    if (rsaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) rsaVar.d.getParent()).removeView(rsaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = rsaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
