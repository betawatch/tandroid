// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rka extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public tld l;
    public tld m;
    public cge n;
    public cge o;
    public View p;

    public rka(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static rka b(String str) {
        rka rkaVar = new rka(8, false);
        rkaVar.f = str;
        return rkaVar;
    }

    public static rka c(TLRPC.User user, boolean z) {
        rka rkaVar = new rka(3, true);
        rkaVar.c = user;
        rkaVar.d = null;
        rkaVar.j = z;
        return rkaVar;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (rka.class == naVar.getClass()) {
                rka rkaVar = (rka) naVar;
                if (this.j == rkaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, rkaVar.g)) {
                            if ((this.l == null) != (rkaVar.l == null)) {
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
        if (obj == null || rka.class != obj.getClass()) {
            return false;
        }
        rka rkaVar = (rka) obj;
        int i = this.a;
        if (i != rkaVar.a) {
            return false;
        }
        if (i == -1 && this.k != rkaVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? dm3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = rkaVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = rkaVar.d;
                if (inputPeer2 != null) {
                    j = dm3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != rkaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, rkaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, rkaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, rkaVar.f) && this.h == rkaVar.h && this.i == rkaVar.i)) {
            return this.a != 10 || this.p == rkaVar.p;
        }
        return false;
    }
}
