// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uda implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ xda d;

    public uda(xda xdaVar, HashSet hashSet, Runnable runnable) {
        this.d = xdaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        xda xdaVar = this.d;
        ArrayList arrayList = xdaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = xdaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                xdaVar.a((wj5) o40.h(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
