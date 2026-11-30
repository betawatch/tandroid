// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h9b {
    public int a;
    public View b;

    public h9b() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, f9b f9bVar) {
        int i = pdc.t0;
        this.a = i;
        this.b = view;
        ce7 s1 = ce7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = ce7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new as2(this, j, view, f9bVar, s1, (byte) 3));
    }
}
