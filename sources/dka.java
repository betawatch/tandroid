// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dka implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ gka d;

    public dka(gka gkaVar, HashSet hashSet, Runnable runnable) {
        this.d = gkaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        gka gkaVar = this.d;
        ArrayList arrayList = gkaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = gkaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                gkaVar.a((ap5) w50.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
