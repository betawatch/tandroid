// default package

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kka implements View.OnKeyListener {
    public boolean a;
    public final /* synthetic */ HashSet b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ nka d;

    public kka(nka nkaVar, HashSet hashSet, Runnable runnable) {
        this.d = nkaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        nka nkaVar = this.d;
        ArrayList arrayList = nkaVar.e;
        if (i == 67) {
            if (keyEvent.getAction() == 0) {
                this.a = nkaVar.b.length() == 0;
                return false;
            }
            if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                nkaVar.a((hp5) y50.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
