// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nba extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public msb l;
    public msb m;
    public zlc n;
    public zlc o;
    public View p;

    public nba(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static nba b(String str) {
        nba nbaVar = new nba(8, false);
        nbaVar.f = str;
        return nbaVar;
    }

    public static nba c(TLRPC.User user, boolean z) {
        nba nbaVar = new nba(3, true);
        nbaVar.c = user;
        nbaVar.d = null;
        nbaVar.j = z;
        return nbaVar;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (nba.class == naVar.getClass()) {
                nba nbaVar = (nba) naVar;
                if (this.j == nbaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, nbaVar.g)) {
                            if ((this.l == null) != (nbaVar.l == null)) {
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
        if (obj == null || nba.class != obj.getClass()) {
            return false;
        }
        nba nbaVar = (nba) obj;
        int i = this.a;
        if (i != nbaVar.a) {
            return false;
        }
        if (i == -1 && this.k != nbaVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? si3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = nbaVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = nbaVar.d;
                if (inputPeer2 != null) {
                    j = si3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != nbaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, nbaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, nbaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, nbaVar.f) && this.h == nbaVar.h && this.i == nbaVar.i)) {
            return this.a != 10 || this.p == nbaVar.p;
        }
        return false;
    }
}
