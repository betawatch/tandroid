// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7b b;

    public /* synthetic */ p7b(r7b r7bVar, byte b) {
        this.a = b;
        this.b = r7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r7b r7bVar = this.b;
        switch (b) {
            case 0:
                if (r7bVar.j.isEmpty()) {
                    r7bVar.i = true;
                    r7b.n = null;
                    q7b q7bVar = r7bVar.f;
                    if (q7bVar != null) {
                        q7bVar.a = false;
                        r7bVar.f = null;
                    }
                    r7bVar.d.removeView(r7bVar.e);
                    if (r7bVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) r7bVar.d.getParent()).removeView(r7bVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = r7bVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
