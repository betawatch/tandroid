// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gja extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public n0c l;
    public n0c m;
    public puc n;
    public puc o;
    public View p;

    public gja(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static gja b(String str) {
        gja gjaVar = new gja(8, false);
        gjaVar.f = str;
        return gjaVar;
    }

    public static gja c(TLRPC.User user, boolean z) {
        gja gjaVar = new gja(3, true);
        gjaVar.c = user;
        gjaVar.d = null;
        gjaVar.j = z;
        return gjaVar;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (gja.class == naVar.getClass()) {
                gja gjaVar = (gja) naVar;
                if (this.j == gjaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, gjaVar.g)) {
                            if ((this.l == null) != (gjaVar.l == null)) {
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
        if (obj == null || gja.class != obj.getClass()) {
            return false;
        }
        gja gjaVar = (gja) obj;
        int i = this.a;
        if (i != gjaVar.a) {
            return false;
        }
        if (i == -1 && this.k != gjaVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? gl3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = gjaVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = gjaVar.d;
                if (inputPeer2 != null) {
                    j = gl3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != gjaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, gjaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, gjaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, gjaVar.f) && this.h == gjaVar.h && this.i == gjaVar.i)) {
            return this.a != 10 || this.p == gjaVar.p;
        }
        return false;
    }
}
