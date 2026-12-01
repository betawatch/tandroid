// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kua b;

    public /* synthetic */ iua(kua kuaVar, byte b) {
        this.a = b;
        this.b = kuaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                if (kuaVar.j.isEmpty()) {
                    kuaVar.i = true;
                    kua.n = null;
                    jua juaVar = kuaVar.f;
                    if (juaVar != null) {
                        juaVar.a = false;
                        kuaVar.f = null;
                    }
                    kuaVar.d.removeView(kuaVar.e);
                    if (kuaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) kuaVar.d.getParent()).removeView(kuaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = kuaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
