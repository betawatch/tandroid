// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hba extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public yrb l;
    public yrb m;
    public nlc n;
    public nlc o;
    public View p;

    public hba(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static hba b(String str) {
        hba hbaVar = new hba(8, false);
        hbaVar.f = str;
        return hbaVar;
    }

    public static hba c(TLRPC.User user, boolean z) {
        hba hbaVar = new hba(3, true);
        hbaVar.c = user;
        hbaVar.d = null;
        hbaVar.j = z;
        return hbaVar;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (hba.class == naVar.getClass()) {
                hba hbaVar = (hba) naVar;
                if (this.j == hbaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, hbaVar.g)) {
                            if ((this.l == null) != (hbaVar.l == null)) {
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
        if (obj == null || hba.class != obj.getClass()) {
            return false;
        }
        hba hbaVar = (hba) obj;
        int i = this.a;
        if (i != hbaVar.a) {
            return false;
        }
        if (i == -1 && this.k != hbaVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? ri3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = hbaVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = hbaVar.d;
                if (inputPeer2 != null) {
                    j = ri3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != hbaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, hbaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, hbaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, hbaVar.f) && this.h == hbaVar.h && this.i == hbaVar.i)) {
            return this.a != 10 || this.p == hbaVar.p;
        }
        return false;
    }
}
