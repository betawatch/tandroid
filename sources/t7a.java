// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t7a implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ w7a d;

    public t7a(w7a w7aVar, HashSet hashSet, Runnable runnable) {
        this.d = w7aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        w7a w7aVar = this.d;
        ArrayList arrayList = w7aVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = w7aVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                w7aVar.a((ag5) m00.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
