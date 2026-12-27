// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dla implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ gla d;

    public dla(gla glaVar, HashSet hashSet, Runnable runnable) {
        this.d = glaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        gla glaVar = this.d;
        ArrayList arrayList = glaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = glaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                glaVar.a((cp5) w50.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
