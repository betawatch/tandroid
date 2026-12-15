// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lba extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public jsb l;
    public jsb m;
    public wlc n;
    public wlc o;
    public View p;

    public lba(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static lba b(String str) {
        lba lbaVar = new lba(8, false);
        lbaVar.f = str;
        return lbaVar;
    }

    public static lba c(TLRPC.User user, boolean z) {
        lba lbaVar = new lba(3, true);
        lbaVar.c = user;
        lbaVar.d = null;
        lbaVar.j = z;
        return lbaVar;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (lba.class == naVar.getClass()) {
                lba lbaVar = (lba) naVar;
                if (this.j == lbaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, lbaVar.g)) {
                            if ((this.l == null) != (lbaVar.l == null)) {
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
        if (obj == null || lba.class != obj.getClass()) {
            return false;
        }
        lba lbaVar = (lba) obj;
        int i = this.a;
        if (i != lbaVar.a) {
            return false;
        }
        if (i == -1 && this.k != lbaVar.k) {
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
            TLRPC.User user2 = lbaVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = lbaVar.d;
                if (inputPeer2 != null) {
                    j = si3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != lbaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, lbaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, lbaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, lbaVar.f) && this.h == lbaVar.h && this.i == lbaVar.i)) {
            return this.a != 10 || this.p == lbaVar.p;
        }
        return false;
    }
}
