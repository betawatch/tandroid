// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eza b;

    public /* synthetic */ cza(eza ezaVar, byte b) {
        this.a = b;
        this.b = ezaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eza ezaVar = this.b;
        switch (b) {
            case 0:
                if (ezaVar.j.isEmpty()) {
                    ezaVar.i = true;
                    eza.n = null;
                    dza dzaVar = ezaVar.f;
                    if (dzaVar != null) {
                        dzaVar.a = false;
                        ezaVar.f = null;
                    }
                    ezaVar.d.removeView(ezaVar.e);
                    if (ezaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) ezaVar.d.getParent()).removeView(ezaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = ezaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
