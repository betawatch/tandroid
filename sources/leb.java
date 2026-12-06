// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class leb {
    public int a;
    public View b;

    public leb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, jeb jebVar) {
        int i = uic.t0;
        this.a = i;
        this.b = view;
        qh7 s1 = qh7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = qh7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new rt2(this, j, view, jebVar, s1, (byte) 3));
    }
}
