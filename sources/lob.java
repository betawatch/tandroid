// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lob {
    public int a;
    public View b;

    public lob() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, job jobVar) {
        int i = ztc.w0;
        this.a = i;
        this.b = view;
        ep7 s1 = ep7.s1(i);
        s1.O1().g0(j, true);
        view.invalidate();
        TL_stories.TL_stories_getPeerStories tL_stories_getPeerStories = new TL_stories.TL_stories_getPeerStories();
        tL_stories_getPeerStories.peer = ep7.s1(this.a).j1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_stories_getPeerStories, new nv2(this, j, view, jobVar, s1, (byte) 3));
    }
}
