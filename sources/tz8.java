// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tz8 implements oh3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ly8 c;

    public tz8(ly8 ly8Var, e eVar, Context context) {
        this.c = ly8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // oh3
    public final void k(sh3 sh3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(sh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), sh3Var.getDialogId(), new deb(this.c));
        }
    }

    @Override // oh3
    public final boolean l() {
        return true;
    }

    @Override // oh3
    public final void s() {
        e eVar = this.a;
        vdb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, ai3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = ai3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new deb(this.c), false);
    }

    @Override // oh3
    public final void o(sh3 sh3Var) {
    }

    @Override // oh3
    public final void v(sh3 sh3Var) {
    }

    @Override // oh3
    public final void w(sh3 sh3Var) {
    }
}
