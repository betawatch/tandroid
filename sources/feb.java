// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class feb extends keb {
    public final String C;
    public final String D;
    public final TL_stories.MediaArea E;
    public final ArrayList F;
    public boolean G;
    public String H;
    public int I;
    public int J;

    public feb(int i, String str, String str2) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = str2;
        this.D = str;
        this.E = null;
    }

    @Override // keb
    public final pa7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (pa7) arrayList.get(i);
        }
        return null;
    }

    @Override // keb
    public final int g() {
        return this.J;
    }

    @Override // keb
    public final ArrayList h() {
        return this.F;
    }

    @Override // keb
    public final int i() {
        return this.i.size();
    }

    @Override // keb
    public final boolean k() {
        return this.G;
    }

    @Override // keb
    public final boolean l() {
        return false;
    }

    @Override // keb
    public final boolean q(int i, List list, boolean z) {
        if (this.G || this.H == null) {
            return false;
        }
        TL_stories.TL_stories_searchPosts tL_stories_searchPosts = new TL_stories.TL_stories_searchPosts();
        tL_stories_searchPosts.offset = this.H;
        tL_stories_searchPosts.limit = i;
        String str = this.C;
        if (str != null) {
            tL_stories_searchPosts.flags |= 1;
            tL_stories_searchPosts.hashtag = str;
        }
        TL_stories.MediaArea mediaArea = this.E;
        if (mediaArea != null) {
            tL_stories_searchPosts.flags |= 2;
            tL_stories_searchPosts.area = mediaArea;
        }
        this.G = true;
        String str2 = this.D;
        boolean isEmpty = TextUtils.isEmpty(str2);
        TLObject tLObject = null;
        int i2 = this.c;
        if (!isEmpty) {
            TLObject c2 = xi7.s1(i2).c2(str2);
            if (c2 == null) {
                xi7.s1(i2).a2().a(str2, null, new x42(this, z, i, list));
                return true;
            }
            tLObject = c2;
        }
        if (tLObject != null) {
            tL_stories_searchPosts.flags |= 4;
            tL_stories_searchPosts.peer = xi7.k1(tLObject);
        }
        this.I = ConnectionsManager.getInstance(i2).sendRequest(tL_stories_searchPosts, new uu9(this, (byte) 11));
        return true;
    }

    @Override // keb
    public final boolean r(int i) {
        return false;
    }

    public feb(int i, TL_stories.MediaArea mediaArea) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = null;
        this.D = null;
        this.E = mediaArea;
    }

    @Override // keb
    public final void j() {
    }

    @Override // keb
    public final void s() {
    }

    @Override // keb
    public final void x() {
    }
}
