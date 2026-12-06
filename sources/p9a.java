// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p9a extends ma {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public vpb l;
    public vpb m;
    public ljc n;
    public ljc o;
    public View p;

    public p9a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static p9a b(String str) {
        p9a p9aVar = new p9a(8, false);
        p9aVar.f = str;
        return p9aVar;
    }

    public static p9a c(TLRPC.User user, boolean z) {
        p9a p9aVar = new p9a(3, true);
        p9aVar.c = user;
        p9aVar.d = null;
        p9aVar.j = z;
        return p9aVar;
    }

    @Override // ma
    public final boolean a(ma maVar) {
        if (this != maVar) {
            if (p9a.class == maVar.getClass()) {
                p9a p9aVar = (p9a) maVar;
                if (this.j == p9aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, p9aVar.g)) {
                            if ((this.l == null) != (p9aVar.l == null)) {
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
        if (obj == null || p9a.class != obj.getClass()) {
            return false;
        }
        p9a p9aVar = (p9a) obj;
        int i = this.a;
        if (i != p9aVar.a) {
            return false;
        }
        if (i == -1 && this.k != p9aVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? ai3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = p9aVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = p9aVar.d;
                if (inputPeer2 != null) {
                    j = ai3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != p9aVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, p9aVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, p9aVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, p9aVar.f) && this.h == p9aVar.h && this.i == p9aVar.i)) {
            return this.a != 10 || this.p == p9aVar.p;
        }
        return false;
    }
}
