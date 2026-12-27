// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bob extends gob {
    public final String C;
    public final String D;
    public final TL_stories.MediaArea E;
    public final ArrayList F;
    public boolean G;
    public String H;
    public int I;
    public int J;

    public bob(int i, String str, String str2) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = str2;
        this.D = str;
        this.E = null;
    }

    @Override // gob
    public final hh7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (hh7) arrayList.get(i);
        }
        return null;
    }

    @Override // gob
    public final int g() {
        return this.J;
    }

    @Override // gob
    public final ArrayList h() {
        return this.F;
    }

    @Override // gob
    public final int i() {
        return this.i.size();
    }

    @Override // gob
    public final boolean k() {
        return this.G;
    }

    @Override // gob
    public final boolean l() {
        return false;
    }

    @Override // gob
    public final boolean q(int i, List list, boolean z) {
        if (this.G || this.H == null) {
            return false;
        }
        ohd ohdVar = new ohd();
        ohdVar.offset = this.H;
        ohdVar.limit = i;
        String str = this.C;
        if (str != null) {
            ohdVar.hashtag = str;
        }
        TL_stories.MediaArea mediaArea = this.E;
        if (mediaArea != null) {
            ohdVar.area = mediaArea;
        }
        this.G = true;
        String str2 = this.D;
        boolean isEmpty = TextUtils.isEmpty(str2);
        TLObject tLObject = null;
        int i2 = this.c;
        if (!isEmpty) {
            TLObject g2 = wp7.w1(i2).g2(str2);
            if (g2 == null) {
                wp7.w1(i2).e2().a(str2, null, new k62(this, z, i, list));
                return true;
            }
            tLObject = g2;
        }
        if (tLObject != null) {
            ohdVar.peer = wp7.o1(tLObject);
        }
        this.I = ConnectionsManager.getInstance(i2).sendRequest(ohdVar, new sia(this, (byte) 9));
        return true;
    }

    @Override // gob
    public final boolean r(int i) {
        return false;
    }

    public bob(int i, TL_stories.MediaArea mediaArea) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = null;
        this.D = null;
        this.E = mediaArea;
    }

    @Override // gob
    public final void j() {
    }

    @Override // gob
    public final void s() {
    }

    @Override // gob
    public final void x() {
    }
}
