// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qja extends na {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public kkd l;
    public kkd m;
    public qee n;
    public qee o;
    public View p;

    public qja(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static qja b(String str) {
        qja qjaVar = new qja(8, false);
        qjaVar.f = str;
        return qjaVar;
    }

    public static qja c(TLRPC.User user, boolean z) {
        qja qjaVar = new qja(3, true);
        qjaVar.c = user;
        qjaVar.d = null;
        qjaVar.j = z;
        return qjaVar;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (qja.class == naVar.getClass()) {
                qja qjaVar = (qja) naVar;
                if (this.j == qjaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, qjaVar.g)) {
                            if ((this.l == null) != (qjaVar.l == null)) {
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
        if (obj == null || qja.class != obj.getClass()) {
            return false;
        }
        qja qjaVar = (qja) obj;
        int i = this.a;
        if (i != qjaVar.a) {
            return false;
        }
        if (i == -1 && this.k != qjaVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? cm3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = qjaVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = qjaVar.d;
                if (inputPeer2 != null) {
                    j = cm3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != qjaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, qjaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, qjaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, qjaVar.f) && this.h == qjaVar.h && this.i == qjaVar.i)) {
            return this.a != 10 || this.p == qjaVar.p;
        }
        return false;
    }
}
