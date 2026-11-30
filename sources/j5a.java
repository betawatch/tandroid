// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j5a implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ m5a d;

    public j5a(m5a m5aVar, HashSet hashSet, Runnable runnable) {
        this.d = m5aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        m5a m5aVar = this.d;
        ArrayList arrayList = m5aVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = m5aVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                m5aVar.a((xd5) b00.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
