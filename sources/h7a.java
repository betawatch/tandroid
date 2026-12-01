// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class h7a extends ja {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public gnb l;
    public gnb m;
    public rgc n;
    public rgc o;
    public View p;

    public h7a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static h7a b(String str) {
        h7a h7aVar = new h7a(8, false);
        h7aVar.f = str;
        return h7aVar;
    }

    public static h7a c(TLRPC.User user, boolean z) {
        h7a h7aVar = new h7a(3, true);
        h7aVar.c = user;
        h7aVar.d = null;
        h7aVar.j = z;
        return h7aVar;
    }

    @Override // ja
    public final boolean a(ja jaVar) {
        if (this != jaVar) {
            if (h7a.class == jaVar.getClass()) {
                h7a h7aVar = (h7a) jaVar;
                if (this.j == h7aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, h7aVar.g)) {
                            if ((this.l == null) != (h7aVar.l == null)) {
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
        if (obj == null || h7a.class != obj.getClass()) {
            return false;
        }
        h7a h7aVar = (h7a) obj;
        int i = this.a;
        if (i != h7aVar.a) {
            return false;
        }
        if (i == -1 && this.k != h7aVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? bh3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = h7aVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = h7aVar.d;
                if (inputPeer2 != null) {
                    j = bh3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != h7aVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, h7aVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, h7aVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, h7aVar.f) && this.h == h7aVar.h && this.i == h7aVar.i)) {
            return this.a != 10 || this.p == h7aVar.p;
        }
        return false;
    }
}
