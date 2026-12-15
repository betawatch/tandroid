// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kba extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public fsb l;
    public fsb m;
    public ulc n;
    public ulc o;
    public View p;

    public kba(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static kba b(String str) {
        kba kbaVar = new kba(8, false);
        kbaVar.f = str;
        return kbaVar;
    }

    public static kba c(TLRPC.User user, boolean z) {
        kba kbaVar = new kba(3, true);
        kbaVar.c = user;
        kbaVar.d = null;
        kbaVar.j = z;
        return kbaVar;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (kba.class == naVar.getClass()) {
                kba kbaVar = (kba) naVar;
                if (this.j == kbaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, kbaVar.g)) {
                            if ((this.l == null) != (kbaVar.l == null)) {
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
        if (obj == null || kba.class != obj.getClass()) {
            return false;
        }
        kba kbaVar = (kba) obj;
        int i = this.a;
        if (i != kbaVar.a) {
            return false;
        }
        if (i == -1 && this.k != kbaVar.k) {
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
            TLRPC.User user2 = kbaVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = kbaVar.d;
                if (inputPeer2 != null) {
                    j = si3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != kbaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, kbaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, kbaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, kbaVar.f) && this.h == kbaVar.h && this.i == kbaVar.i)) {
            return this.a != 10 || this.p == kbaVar.p;
        }
        return false;
    }
}
