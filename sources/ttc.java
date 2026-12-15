// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class ttc {
    public static long g;
    public final egb a;
    public final int b;
    public final long c;
    public int d;
    public boolean e;
    public final tlc f = new tlc(this, (byte) 10);

    public ttc(int i, long j, egb egbVar) {
        this.b = i;
        this.a = egbVar;
        this.c = j;
    }

    public void a(ArrayList arrayList) {
        TL_stories.PeerStories x = this.a.x(this.c);
        if (x == null || x.stories == null) {
            return;
        }
        int i = 0;
        while (i < x.stories.size()) {
            i = jo4.g(x.stories.get(i).id, i, 1, arrayList);
        }
    }

    public final void b(boolean z) {
        if (this.e == z) {
            return;
        }
        if (z) {
            this.e = true;
            c();
        } else {
            this.e = false;
            bm.r(this.f);
            ConnectionsManager.getInstance(this.b).cancelRequest(this.d, false);
            this.d = 0;
        }
    }

    public final void c() {
        if (this.e) {
            long currentTimeMillis = 10000 - (System.currentTimeMillis() - g);
            if (currentTimeMillis > 0) {
                tlc tlcVar = this.f;
                bm.r(tlcVar);
                bm.g3(tlcVar, currentTimeMillis);
                return;
            }
            if (this.d == 0) {
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = new TL_stories.TL_stories_getStoriesViews();
                a(tL_stories_getStoriesViews.id);
                if (!tL_stories_getStoriesViews.id.isEmpty()) {
                    int i = this.b;
                    tL_stories_getStoriesViews.peer = oj7.s1(i).j1(this.c);
                    this.d = ConnectionsManager.getInstance(i).sendRequest(tL_stories_getStoriesViews, new w2b(this, tL_stories_getStoriesViews, (byte) 21));
                    return;
                }
            }
            this.d = 0;
            this.e = false;
        }
    }

    public boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        byte b = 0;
        if (tL_stories_storyViews != null && tL_stories_storyViews.views != null) {
            long j = this.c;
            egb egbVar = this.a;
            TL_stories.PeerStories x = egbVar.x(j);
            if (x != null && !x.stories.isEmpty()) {
                for (int i = 0; i < tL_stories_storyViews.views.size(); i++) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == ((Integer) arrayList.get(i)).intValue()) {
                            x.stories.get(i2).views = tL_stories_storyViews.views.get(i);
                        }
                    }
                }
                pgb pgbVar = egbVar.k;
                pgbVar.b.a.b(new ogb(pgbVar, x, b));
                return true;
            }
        }
        return false;
    }
}
