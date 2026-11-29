// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e5a extends ka {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public jmb l;
    public jmb m;
    public qec n;
    public qec o;
    public View p;

    public e5a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static e5a b(String str) {
        e5a e5aVar = new e5a(8, false);
        e5aVar.f = str;
        return e5aVar;
    }

    public static e5a c(TLRPC.User user, boolean z) {
        e5a e5aVar = new e5a(3, true);
        e5aVar.c = user;
        e5aVar.d = null;
        e5aVar.j = z;
        return e5aVar;
    }

    @Override // ka
    public final boolean a(ka kaVar) {
        if (this != kaVar) {
            if (e5a.class == kaVar.getClass()) {
                e5a e5aVar = (e5a) kaVar;
                if (this.j == e5aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, e5aVar.g)) {
                            if ((this.l == null) != (e5aVar.l == null)) {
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
        if (obj == null || e5a.class != obj.getClass()) {
            return false;
        }
        e5a e5aVar = (e5a) obj;
        int i = this.a;
        if (i != e5aVar.a) {
            return false;
        }
        if (i == -1 && this.k != e5aVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? fh3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = e5aVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = e5aVar.d;
                if (inputPeer2 != null) {
                    j = fh3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != e5aVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, e5aVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, e5aVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, e5aVar.f) && this.h == e5aVar.h && this.i == e5aVar.i)) {
            return this.a != 10 || this.p == e5aVar.p;
        }
        return false;
    }
}
