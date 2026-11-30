// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q6a implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ t6a d;

    public q6a(t6a t6aVar, HashSet hashSet, Runnable runnable) {
        this.d = t6aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        t6a t6aVar = this.d;
        ArrayList arrayList = t6aVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = t6aVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                t6aVar.a((bf5) b00.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
