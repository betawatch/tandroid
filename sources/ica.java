// default package

import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ica extends la {
    public k2d c;
    public g8c d;
    public nbd e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public hge l;
    public hge m;
    public iaf n;
    public iaf o;
    public View p;

    public ica(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static ica b(String str) {
        ica icaVar = new ica(8, false);
        icaVar.f = str;
        return icaVar;
    }

    public static ica c(k2d k2dVar, boolean z) {
        ica icaVar = new ica(3, true);
        icaVar.c = k2dVar;
        icaVar.d = null;
        icaVar.j = z;
        return icaVar;
    }

    @Override // la
    public final boolean a(la laVar) {
        if (this != laVar) {
            if (ica.class == laVar.getClass()) {
                ica icaVar = (ica) laVar;
                if (this.j == icaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, icaVar.g)) {
                            if ((this.l == null) != (icaVar.l == null)) {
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
        if (obj == null || ica.class != obj.getClass()) {
            return false;
        }
        ica icaVar = (ica) obj;
        int i = this.a;
        if (i != icaVar.a) {
            return false;
        }
        if (i == -1 && this.k != icaVar.k) {
            return false;
        }
        if (i == 3) {
            k2d k2dVar = this.c;
            long j = 0;
            if (k2dVar != null) {
                m = k2dVar.id;
            } else {
                g8c g8cVar = this.d;
                m = g8cVar != null ? gj3.m(g8cVar) : 0L;
            }
            k2d k2dVar2 = icaVar.c;
            if (k2dVar2 != null) {
                j = k2dVar2.id;
            } else {
                g8c g8cVar2 = icaVar.d;
                if (g8cVar2 != null) {
                    j = gj3.m(g8cVar2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != icaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, icaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, icaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, icaVar.f) && this.h == icaVar.h && this.i == icaVar.i)) {
            return this.a != 10 || this.p == icaVar.p;
        }
        return false;
    }
}
