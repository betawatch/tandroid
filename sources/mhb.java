// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_stories_searchPosts;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class mhb extends rhb {
    public final String C;
    public final String D;
    public final TL_stories.MediaArea E;
    public final ArrayList F;
    public boolean G;
    public String H;
    public int I;
    public int J;

    public mhb(int i, String str, String str2) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = str2;
        this.D = str;
        this.E = null;
    }

    @Override // rhb
    public final fc7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (fc7) arrayList.get(i);
        }
        return null;
    }

    @Override // rhb
    public final int g() {
        return this.J;
    }

    @Override // rhb
    public final ArrayList h() {
        return this.F;
    }

    @Override // rhb
    public final int i() {
        return this.i.size();
    }

    @Override // rhb
    public final boolean k() {
        return this.G;
    }

    @Override // rhb
    public final boolean l() {
        return false;
    }

    @Override // rhb
    public final boolean q(int i, List list, boolean z) {
        if (this.G || this.H == null) {
            return false;
        }
        TLMethod_stories_searchPosts tLMethod_stories_searchPosts = new TLMethod_stories_searchPosts();
        tLMethod_stories_searchPosts.offset = this.H;
        tLMethod_stories_searchPosts.limit = i;
        String str = this.C;
        if (str != null) {
            tLMethod_stories_searchPosts.hashtag = str;
        }
        TL_stories.MediaArea mediaArea = this.E;
        if (mediaArea != null) {
            tLMethod_stories_searchPosts.area = mediaArea;
        }
        this.G = true;
        String str2 = this.D;
        boolean isEmpty = TextUtils.isEmpty(str2);
        TLObject tLObject = null;
        int i2 = this.c;
        if (!isEmpty) {
            TLObject e2 = pk7.u1(i2).e2(str2);
            if (e2 == null) {
                pk7.u1(i2).c2().a(str2, null, new n42(this, z, i, list));
                return true;
            }
            tLObject = e2;
        }
        if (tLObject != null) {
            tLMethod_stories_searchPosts.peer = pk7.m1(tLObject);
        }
        this.I = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_stories_searchPosts, new mca(this, (byte) 9));
        return true;
    }

    @Override // rhb
    public final boolean r(int i) {
        return false;
    }

    public mhb(int i, TL_stories.MediaArea mediaArea) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = null;
        this.D = null;
        this.E = mediaArea;
    }

    @Override // rhb
    public final void j() {
    }

    @Override // rhb
    public final void s() {
    }

    @Override // rhb
    public final void x() {
    }
}
