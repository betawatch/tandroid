// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q9a implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ t9a d;

    public q9a(t9a t9aVar, HashSet hashSet, Runnable runnable) {
        this.d = t9aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        t9a t9aVar = this.d;
        ArrayList arrayList = t9aVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = t9aVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                t9aVar.a((ch5) a10.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
