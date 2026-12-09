// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kaa extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public ahb l;
    public ahb m;
    public ekc n;
    public ekc o;
    public View p;

    public kaa(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static kaa b(String str) {
        kaa kaaVar = new kaa(8, false);
        kaaVar.f = str;
        return kaaVar;
    }

    public static kaa c(TLRPC.User user, boolean z) {
        kaa kaaVar = new kaa(3, true);
        kaaVar.c = user;
        kaaVar.d = null;
        kaaVar.j = z;
        return kaaVar;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (kaa.class == naVar.getClass()) {
                kaa kaaVar = (kaa) naVar;
                if (this.j == kaaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, kaaVar.g)) {
                            if ((this.l == null) != (kaaVar.l == null)) {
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
        if (obj == null || kaa.class != obj.getClass()) {
            return false;
        }
        kaa kaaVar = (kaa) obj;
        int i = this.a;
        if (i != kaaVar.a) {
            return false;
        }
        if (i == -1 && this.k != kaaVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? gi3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = kaaVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = kaaVar.d;
                if (inputPeer2 != null) {
                    j = gi3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != kaaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, kaaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, kaaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, kaaVar.f) && this.h == kaaVar.h && this.i == kaaVar.i)) {
            return this.a != 10 || this.p == kaaVar.p;
        }
        return false;
    }
}
