// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b3b extends g3b {
    public final String C;
    public final String D;
    public final m8c E;
    public final ArrayList F;
    public boolean G;
    public String H;
    public int I;
    public int J;

    public b3b(int i, String str, String str2) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = str2;
        this.D = str;
        this.E = null;
    }

    @Override // g3b
    public final n57 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (n57) arrayList.get(i);
        }
        return null;
    }

    @Override // g3b
    public final int g() {
        return this.J;
    }

    @Override // g3b
    public final ArrayList h() {
        return this.F;
    }

    @Override // g3b
    public final int i() {
        return this.i.size();
    }

    @Override // g3b
    public final boolean k() {
        return this.G;
    }

    @Override // g3b
    public final boolean l() {
        return false;
    }

    @Override // g3b
    public final boolean q(int i, List list, boolean z) {
        if (this.G || this.H == null) {
            return false;
        }
        bne bneVar = new bne();
        bneVar.offset = this.H;
        bneVar.limit = i;
        String str = this.C;
        if (str != null) {
            bneVar.hashtag = str;
        }
        m8c m8cVar = this.E;
        if (m8cVar != null) {
            bneVar.area = m8cVar;
        }
        this.G = true;
        String str2 = this.D;
        boolean isEmpty = TextUtils.isEmpty(str2);
        TLObject tLObject = null;
        int i2 = this.c;
        if (!isEmpty) {
            TLObject g2 = rd7.w1(i2).g2(str2);
            if (g2 == null) {
                rd7.w1(i2).e2().Q(str2, null, new x22(this, z, i, list));
                return true;
            }
            tLObject = g2;
        }
        if (tLObject != null) {
            bneVar.peer = rd7.r1(tLObject);
        }
        this.I = ConnectionsManager.getInstance(i2).sendRequest(bneVar, new xfa(this, (byte) 8));
        return true;
    }

    @Override // g3b
    public final boolean r(int i) {
        return false;
    }

    @Override // g3b
    public final void j() {
    }

    @Override // g3b
    public final void s() {
    }

    @Override // g3b
    public final void x() {
    }

    public b3b(int i, m8c m8cVar) {
        super(i, 0L, 3, -1, null);
        this.F = new ArrayList();
        this.H = "";
        this.C = null;
        this.D = null;
        this.E = m8cVar;
    }
}
