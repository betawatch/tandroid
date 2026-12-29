// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kfb extends pfb {
    public final String C;
    public final String D;
    public final mdc E;
    public final ArrayList F;
    public boolean G;
    public String H;
    public int I;
    public int J;

    public kfb(int i, String str, String str2) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = str2;
        this.D = str;
        this.E = null;
    }

    @Override // pfb
    public final dc7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (dc7) arrayList.get(i);
        }
        return null;
    }

    @Override // pfb
    public final int g() {
        return this.J;
    }

    @Override // pfb
    public final ArrayList h() {
        return this.F;
    }

    @Override // pfb
    public final int i() {
        return this.i.size();
    }

    @Override // pfb
    public final boolean k() {
        return this.G;
    }

    @Override // pfb
    public final boolean l() {
        return false;
    }

    @Override // pfb
    public final boolean q(int i, List list, boolean z) {
        if (this.G || this.H == null) {
            return false;
        }
        sde sdeVar = new sde();
        sdeVar.offset = this.H;
        sdeVar.limit = i;
        String str = this.C;
        if (str != null) {
            sdeVar.hashtag = str;
        }
        mdc mdcVar = this.E;
        if (mdcVar != null) {
            sdeVar.area = mdcVar;
        }
        this.G = true;
        String str2 = this.D;
        boolean isEmpty = TextUtils.isEmpty(str2);
        TLObject tLObject = null;
        int i2 = this.c;
        if (!isEmpty) {
            TLObject g2 = mk7.w1(i2).g2(str2);
            if (g2 == null) {
                mk7.w1(i2).e2().a(str2, null, new o42(this, z, i, list));
                return true;
            }
            tLObject = g2;
        }
        if (tLObject != null) {
            sdeVar.peer = mk7.r1(tLObject);
        }
        this.I = ConnectionsManager.getInstance(i2).sendRequest(sdeVar, new dra(this, (byte) 8));
        return true;
    }

    @Override // pfb
    public final boolean r(int i) {
        return false;
    }

    @Override // pfb
    public final void j() {
    }

    @Override // pfb
    public final void s() {
    }

    @Override // pfb
    public final void x() {
    }

    public kfb(int i, mdc mdcVar) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = null;
        this.D = null;
        this.E = mdcVar;
    }
}
