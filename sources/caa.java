// default package

import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class caa extends ma {
    public TLRPC.User c;
    public TLRPC.InputPeer d;
    public TLRPC.TL_help_country e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public tib l;
    public tib m;
    public ujc n;
    public ujc o;
    public View p;

    public caa(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static caa b(String str) {
        caa caaVar = new caa(8, false);
        caaVar.f = str;
        return caaVar;
    }

    public static caa c(TLRPC.User user, boolean z) {
        caa caaVar = new caa(3, true);
        caaVar.c = user;
        caaVar.d = null;
        caaVar.j = z;
        return caaVar;
    }

    @Override // ma
    public final boolean a(ma maVar) {
        if (this != maVar) {
            if (caa.class == maVar.getClass()) {
                caa caaVar = (caa) maVar;
                if (this.j == caaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, caaVar.g)) {
                            if ((this.l == null) != (caaVar.l == null)) {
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
        if (obj == null || caa.class != obj.getClass()) {
            return false;
        }
        caa caaVar = (caa) obj;
        int i = this.a;
        if (i != caaVar.a) {
            return false;
        }
        if (i == -1 && this.k != caaVar.k) {
            return false;
        }
        if (i == 3) {
            TLRPC.User user = this.c;
            long j = 0;
            if (user != null) {
                m = user.id;
            } else {
                TLRPC.InputPeer inputPeer = this.d;
                m = inputPeer != null ? fi3.m(inputPeer) : 0L;
            }
            TLRPC.User user2 = caaVar.c;
            if (user2 != null) {
                j = user2.id;
            } else {
                TLRPC.InputPeer inputPeer2 = caaVar.d;
                if (inputPeer2 != null) {
                    j = fi3.m(inputPeer2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != caaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, caaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, caaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, caaVar.f) && this.h == caaVar.h && this.i == caaVar.i)) {
            return this.a != 10 || this.p == caaVar.p;
        }
        return false;
    }
}
