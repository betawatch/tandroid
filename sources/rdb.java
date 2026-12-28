// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rdb extends wdb {
    public final String C;
    public final String D;
    public final uac E;
    public final ArrayList F;
    public boolean G;
    public String H;
    public int I;
    public int J;

    public rdb(int i, String str, String str2) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = str2;
        this.D = str;
        this.E = null;
    }

    @Override // wdb
    public final xa7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (xa7) arrayList.get(i);
        }
        return null;
    }

    @Override // wdb
    public final int g() {
        return this.J;
    }

    @Override // wdb
    public final ArrayList h() {
        return this.F;
    }

    @Override // wdb
    public final int i() {
        return this.i.size();
    }

    @Override // wdb
    public final boolean k() {
        return this.G;
    }

    @Override // wdb
    public final boolean l() {
        return false;
    }

    @Override // wdb
    public final boolean q(int i, List list, boolean z) {
        if (this.G || this.H == null) {
            return false;
        }
        vae vaeVar = new vae();
        vaeVar.offset = this.H;
        vaeVar.limit = i;
        String str = this.C;
        if (str != null) {
            vaeVar.hashtag = str;
        }
        uac uacVar = this.E;
        if (uacVar != null) {
            vaeVar.area = uacVar;
        }
        this.G = true;
        String str2 = this.D;
        boolean isEmpty = TextUtils.isEmpty(str2);
        TLObject tLObject = null;
        int i2 = this.c;
        if (!isEmpty) {
            TLObject g2 = gj7.w1(i2).g2(str2);
            if (g2 == null) {
                gj7.w1(i2).e2().a(str2, null, new n42(this, z, i, list));
                return true;
            }
            tLObject = g2;
        }
        if (tLObject != null) {
            vaeVar.peer = gj7.r1(tLObject);
        }
        this.I = ConnectionsManager.getInstance(i2).sendRequest(vaeVar, new kpa(this, (byte) 8));
        return true;
    }

    @Override // wdb
    public final boolean r(int i) {
        return false;
    }

    @Override // wdb
    public final void j() {
    }

    @Override // wdb
    public final void s() {
    }

    @Override // wdb
    public final void x() {
    }

    public rdb(int i, uac uacVar) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = null;
        this.D = null;
        this.E = uacVar;
    }
}
