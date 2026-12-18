// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sja implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ vja d;

    public sja(vja vjaVar, HashSet hashSet, Runnable runnable) {
        this.d = vjaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        vja vjaVar = this.d;
        ArrayList arrayList = vjaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = vjaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                vjaVar.a((eo5) y40.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
