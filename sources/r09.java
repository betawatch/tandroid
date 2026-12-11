// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r09 implements th3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ kz8 c;

    public r09(kz8 kz8Var, e eVar, Context context) {
        this.c = kz8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // th3
    public final void k(xh3 xh3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(xh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), xh3Var.getDialogId(), new ueb(this.c));
        }
    }

    @Override // th3
    public final boolean l() {
        return true;
    }

    @Override // th3
    public final void s() {
        e eVar = this.a;
        meb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, fi3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = fi3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new ueb(this.c), false);
    }

    @Override // th3
    public final void o(xh3 xh3Var) {
    }

    @Override // th3
    public final void v(xh3 xh3Var) {
    }

    @Override // th3
    public final void w(xh3 xh3Var) {
    }
}
