// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class u7a implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ x7a d;

    public u7a(x7a x7aVar, HashSet hashSet, Runnable runnable) {
        this.d = x7aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        x7a x7aVar = this.d;
        ArrayList arrayList = x7aVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = x7aVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                x7aVar.a((zf5) m00.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
