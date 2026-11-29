// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fsa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hsa b;

    public /* synthetic */ fsa(hsa hsaVar, byte b) {
        this.a = b;
        this.b = hsaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hsa hsaVar = this.b;
        switch (b) {
            case 0:
                if (hsaVar.j.isEmpty()) {
                    hsaVar.i = true;
                    hsa.n = null;
                    gsa gsaVar = hsaVar.f;
                    if (gsaVar != null) {
                        gsaVar.a = false;
                        hsaVar.f = null;
                    }
                    hsaVar.d.removeView(hsaVar.e);
                    if (hsaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) hsaVar.d.getParent()).removeView(hsaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = hsaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
