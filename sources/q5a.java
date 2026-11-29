// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q5a implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ t5a d;

    public q5a(t5a t5aVar, HashSet hashSet, Runnable runnable) {
        this.d = t5aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        t5a t5aVar = this.d;
        ArrayList arrayList = t5aVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = t5aVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                t5aVar.a((te5) b10.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
