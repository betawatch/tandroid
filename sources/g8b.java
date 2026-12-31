// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g8b extends l8b {
    public final String C;
    public final String D;
    public final r9c E;
    public final ArrayList F;
    public boolean G;
    public String H;
    public int I;
    public int J;

    public g8b(int i, String str, String str2) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = str2;
        this.D = str;
        this.E = null;
    }

    @Override // l8b
    public final z77 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (z77) arrayList.get(i);
        }
        return null;
    }

    @Override // l8b
    public final int g() {
        return this.J;
    }

    @Override // l8b
    public final ArrayList h() {
        return this.F;
    }

    @Override // l8b
    public final int i() {
        return this.i.size();
    }

    @Override // l8b
    public final boolean k() {
        return this.G;
    }

    @Override // l8b
    public final boolean l() {
        return false;
    }

    @Override // l8b
    public final boolean q(int i, List list, boolean z) {
        if (this.G || this.H == null) {
            return false;
        }
        tme tmeVar = new tme();
        tmeVar.offset = this.H;
        tmeVar.limit = i;
        String str = this.C;
        if (str != null) {
            tmeVar.hashtag = str;
        }
        r9c r9cVar = this.E;
        if (r9cVar != null) {
            tmeVar.area = r9cVar;
        }
        this.G = true;
        String str2 = this.D;
        boolean isEmpty = TextUtils.isEmpty(str2);
        TLObject tLObject = null;
        int i2 = this.c;
        if (!isEmpty) {
            TLObject g2 = gg7.w1(i2).g2(str2);
            if (g2 == null) {
                gg7.w1(i2).e2().A(str2, null, new k32(this, z, i, list));
                return true;
            }
            tLObject = g2;
        }
        if (tLObject != null) {
            tmeVar.peer = gg7.r1(tLObject);
        }
        this.I = ConnectionsManager.getInstance(i2).sendRequest(tmeVar, new oka(this, (byte) 8));
        return true;
    }

    @Override // l8b
    public final boolean r(int i) {
        return false;
    }

    @Override // l8b
    public final void j() {
    }

    @Override // l8b
    public final void s() {
    }

    @Override // l8b
    public final void x() {
    }

    public g8b(int i, r9c r9cVar) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = null;
        this.D = null;
        this.E = r9cVar;
    }
}
