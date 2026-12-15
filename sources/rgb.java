// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rgb {
    public int a;
    public View b;

    public rgb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, pgb pgbVar) {
        int i = glc.t0;
        this.a = i;
        this.b = view;
        mj7 s1 = mj7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = mj7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new hu2(this, j, view, pgbVar, s1, (byte) 3));
    }
}
