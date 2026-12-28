// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bba implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ eba d;

    public bba(eba ebaVar, HashSet hashSet, Runnable runnable) {
        this.d = ebaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        eba ebaVar = this.d;
        ArrayList arrayList = ebaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = ebaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                ebaVar.a((pj5) h50.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
