// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class paa implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ saa d;

    public paa(saa saaVar, HashSet hashSet, Runnable runnable) {
        this.d = saaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        saa saaVar = this.d;
        ArrayList arrayList = saaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = saaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                saaVar.a((li5) j10.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
