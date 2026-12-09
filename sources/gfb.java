// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gfb {
    public int a;
    public View b;

    public gfb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, efb efbVar) {
        int i = njc.t0;
        this.a = i;
        this.b = view;
        xi7 s1 = xi7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = xi7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new wt2(this, j, view, efbVar, s1, (byte) 3));
    }
}
