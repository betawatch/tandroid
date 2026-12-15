// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class rtc {
    public static long g;
    public final cgb a;
    public final int b;
    public final long c;
    public int d;
    public boolean e;
    public final toc f = new toc(this, (byte) 9);

    public rtc(int i, long j, cgb cgbVar) {
        this.b = i;
        this.a = cgbVar;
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
                toc tocVar = this.f;
                bm.r(tocVar);
                bm.g3(tocVar, currentTimeMillis);
                return;
            }
            if (this.d == 0) {
                TL_stories.TL_stories_getStoriesViews tL_stories_getStoriesViews = new TL_stories.TL_stories_getStoriesViews();
                a(tL_stories_getStoriesViews.id);
                if (!tL_stories_getStoriesViews.id.isEmpty()) {
                    int i = this.b;
                    tL_stories_getStoriesViews.peer = mj7.s1(i).j1(this.c);
                    this.d = ConnectionsManager.getInstance(i).sendRequest(tL_stories_getStoriesViews, new u2b(this, tL_stories_getStoriesViews, (byte) 21));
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
            cgb cgbVar = this.a;
            TL_stories.PeerStories x = cgbVar.x(j);
            if (x != null && !x.stories.isEmpty()) {
                for (int i = 0; i < tL_stories_storyViews.views.size(); i++) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == ((Integer) arrayList.get(i)).intValue()) {
                            x.stories.get(i2).views = tL_stories_storyViews.views.get(i);
                        }
                    }
                }
                ngb ngbVar = cgbVar.k;
                ngbVar.b.a.b(new mgb(ngbVar, x, b));
                return true;
            }
        }
        return false;
    }
}
