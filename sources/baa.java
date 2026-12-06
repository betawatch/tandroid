// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class baa implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ eaa d;

    public baa(eaa eaaVar, HashSet hashSet, Runnable runnable) {
        this.d = eaaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        eaa eaaVar = this.d;
        ArrayList arrayList = eaaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = eaaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                eaaVar.a((ih5) f10.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
