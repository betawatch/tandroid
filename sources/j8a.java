// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class j8a implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ m8a d;

    public j8a(m8a m8aVar, HashSet hashSet, Runnable runnable) {
        this.d = m8aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        m8a m8aVar = this.d;
        ArrayList arrayList = m8aVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = m8aVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                m8aVar.a((vg5) a10.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
