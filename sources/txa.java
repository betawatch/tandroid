// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class txa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vxa b;

    public /* synthetic */ txa(vxa vxaVar, byte b) {
        this.a = b;
        this.b = vxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vxa vxaVar = this.b;
        switch (b) {
            case 0:
                if (vxaVar.j.isEmpty()) {
                    vxaVar.i = true;
                    vxa.n = null;
                    uxa uxaVar = vxaVar.f;
                    if (uxaVar != null) {
                        uxaVar.a = false;
                        vxaVar.f = null;
                    }
                    vxaVar.d.removeView(vxaVar.e);
                    if (vxaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) vxaVar.d.getParent()).removeView(vxaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = vxaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
