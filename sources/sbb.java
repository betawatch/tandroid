// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class sbb {
    public int a;
    public View b;

    public sbb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, qbb qbbVar) {
        int i = bgc.t0;
        this.a = i;
        this.b = view;
        fg7 s1 = fg7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = fg7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new us2(this, j, view, qbbVar, s1, (byte) 3));
    }
}
