// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lla implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ ola d;

    public lla(ola olaVar, HashSet hashSet, Runnable runnable) {
        this.d = olaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        ola olaVar = this.d;
        ArrayList arrayList = olaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = olaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                olaVar.a((lp5) y50.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
