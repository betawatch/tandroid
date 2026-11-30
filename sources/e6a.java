// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e6a extends ka {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public anb l;
    public anb m;
    public mfc n;
    public mfc o;
    public View p;

    public e6a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static e6a b(String str) {
        e6a e6aVar = new e6a(8, false);
        e6aVar.f = str;
        return e6aVar;
    }

    public static e6a c(TLRPC.User user, boolean z) {
        e6a e6aVar = new e6a(3, true);
        e6aVar.c = user;
        e6aVar.d = null;
        e6aVar.j = z;
        return e6aVar;
    }

    @Override // ka
    public final boolean a(ka kaVar) {
        if (this != kaVar) {
            if (e6a.class == kaVar.getClass()) {
                e6a e6aVar = (e6a) kaVar;
                if (this.j == e6aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, e6aVar.g)) {
                            if ((this.l == null) != (e6aVar.l == null)) {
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
        if (obj == null || e6a.class != obj.getClass()) {
            return false;
        }
        e6a e6aVar = (e6a) obj;
        int i = this.a;
        if (i != e6aVar.a) {
            return false;
        }
        if (i == -1 && this.k != e6aVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? ig3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = e6aVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = e6aVar.d;
                if (inputPeer2 != null) {
                    j = ig3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != e6aVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, e6aVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, e6aVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, e6aVar.f) && this.h == e6aVar.h && this.i == e6aVar.i)) {
            return this.a != 10 || this.p == e6aVar.p;
        }
        return false;
    }
}
