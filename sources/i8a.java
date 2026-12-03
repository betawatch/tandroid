// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i8a implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ l8a d;

    public i8a(l8a l8aVar, HashSet hashSet, Runnable runnable) {
        this.d = l8aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        l8a l8aVar = this.d;
        ArrayList arrayList = l8aVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = l8aVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                l8aVar.a((tg5) z00.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
