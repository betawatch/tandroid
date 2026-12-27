// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class apb extends fpb {
    public final String C;
    public final String D;
    public final TL_stories.MediaArea E;
    public final ArrayList F;
    public boolean G;
    public String H;
    public int I;
    public int J;

    public apb(int i, String str, String str2) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = str2;
        this.D = str;
        this.E = null;
    }

    @Override // fpb
    public final vh7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (vh7) arrayList.get(i);
        }
        return null;
    }

    @Override // fpb
    public final int g() {
        return this.J;
    }

    @Override // fpb
    public final ArrayList h() {
        return this.F;
    }

    @Override // fpb
    public final int i() {
        return this.i.size();
    }

    @Override // fpb
    public final boolean k() {
        return this.G;
    }

    @Override // fpb
    public final boolean l() {
        return false;
    }

    @Override // fpb
    public final boolean q(int i, List list, boolean z) {
        if (this.G || this.H == null) {
            return false;
        }
        yid yidVar = new yid();
        yidVar.offset = this.H;
        yidVar.limit = i;
        String str = this.C;
        if (str != null) {
            yidVar.hashtag = str;
        }
        TL_stories.MediaArea mediaArea = this.E;
        if (mediaArea != null) {
            yidVar.area = mediaArea;
        }
        this.G = true;
        String str2 = this.D;
        boolean isEmpty = TextUtils.isEmpty(str2);
        TLObject tLObject = null;
        int i2 = this.c;
        if (!isEmpty) {
            TLObject g2 = kq7.w1(i2).g2(str2);
            if (g2 == null) {
                kq7.w1(i2).e2().a(str2, null, new l62(this, z, i, list));
                return true;
            }
            tLObject = g2;
        }
        if (tLObject != null) {
            yidVar.peer = kq7.o1(tLObject);
        }
        this.I = ConnectionsManager.getInstance(i2).sendRequest(yidVar, new sja(this, (byte) 9));
        return true;
    }

    @Override // fpb
    public final boolean r(int i) {
        return false;
    }

    public apb(int i, TL_stories.MediaArea mediaArea) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = null;
        this.D = null;
        this.E = mediaArea;
    }

    @Override // fpb
    public final void j() {
    }

    @Override // fpb
    public final void s() {
    }

    @Override // fpb
    public final void x() {
    }
}
