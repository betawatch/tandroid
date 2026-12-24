// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ida extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public sub l;
    public sub m;
    public poc n;
    public poc o;
    public View p;

    public ida(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static ida b(String str) {
        ida idaVar = new ida(8, false);
        idaVar.f = str;
        return idaVar;
    }

    public static ida c(TLRPC.User user, boolean z) {
        ida idaVar = new ida(3, true);
        idaVar.c = user;
        idaVar.d = null;
        idaVar.j = z;
        return idaVar;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (ida.class == naVar.getClass()) {
                ida idaVar = (ida) naVar;
                if (this.j == idaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, idaVar.g)) {
                            if ((this.l == null) != (idaVar.l == null)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        long m;
        if (this == obj) {
            return true;
        }
        if (obj == null || ida.class != obj.getClass()) {
            return false;
        }
        ida idaVar = (ida) obj;
        int i = this.a;
        if (i != idaVar.a) {
            return false;
        }
        if (i == -1 && this.k != idaVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? qi3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = idaVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = idaVar.d;
                if (inputPeer2 != null) {
                    j = qi3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != idaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, idaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, idaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, idaVar.f) && this.h == idaVar.h && this.i == idaVar.i)) {
            return this.a != 10 || this.p == idaVar.p;
        }
        return false;
    }
}
