// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class lcb {
    public int a;
    public View b;

    public lcb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, jcb jcbVar) {
        int i = xgc.t0;
        this.a = i;
        this.b = view;
        yg7 s1 = yg7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = yg7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new mt2(this, j, view, jcbVar, s1, (byte) 3));
    }
}
