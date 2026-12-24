// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1b b;

    public /* synthetic */ a1b(c1b c1bVar, byte b) {
        this.a = b;
        this.b = c1bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c1b c1bVar = this.b;
        switch (b) {
            case 0:
                if (c1bVar.j.isEmpty()) {
                    c1bVar.i = true;
                    c1b.n = null;
                    b1b b1bVar = c1bVar.f;
                    if (b1bVar != null) {
                        b1bVar.a = false;
                        c1bVar.f = null;
                    }
                    c1bVar.d.removeView(c1bVar.e);
                    if (c1bVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) c1bVar.d.getParent()).removeView(c1bVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = c1bVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
