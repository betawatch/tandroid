// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class i7a extends ja {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public hnb l;
    public hnb m;
    public ugc n;
    public ugc o;
    public View p;

    public i7a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static i7a b(String str) {
        i7a i7aVar = new i7a(8, false);
        i7aVar.f = str;
        return i7aVar;
    }

    public static i7a c(TLRPC.User user, boolean z) {
        i7a i7aVar = new i7a(3, true);
        i7aVar.c = user;
        i7aVar.d = null;
        i7aVar.j = z;
        return i7aVar;
    }

    @Override // ja
    public final boolean a(ja jaVar) {
        if (this != jaVar) {
            if (i7a.class == jaVar.getClass()) {
                i7a i7aVar = (i7a) jaVar;
                if (this.j == i7aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, i7aVar.g)) {
                            if ((this.l == null) != (i7aVar.l == null)) {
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
        if (obj == null || i7a.class != obj.getClass()) {
            return false;
        }
        i7a i7aVar = (i7a) obj;
        int i = this.a;
        if (i != i7aVar.a) {
            return false;
        }
        if (i == -1 && this.k != i7aVar.k) {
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
            TLRPC.User user2 = i7aVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = i7aVar.d;
                if (inputPeer2 != null) {
                    j = bh3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != i7aVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, i7aVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, i7aVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, i7aVar.f) && this.h == i7aVar.h && this.i == i7aVar.i)) {
            return this.a != 10 || this.p == i7aVar.p;
        }
        return false;
    }
}
