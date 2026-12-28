// default package

import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class naa extends la {
    public qzc c;
    public p5c d;
    public t8d e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public lde l;
    public lde m;
    public q6f n;
    public q6f o;
    public View p;

    public naa(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static naa b(String str) {
        naa naaVar = new naa(8, false);
        naaVar.f = str;
        return naaVar;
    }

    public static naa c(qzc qzcVar, boolean z) {
        naa naaVar = new naa(3, true);
        naaVar.c = qzcVar;
        naaVar.d = null;
        naaVar.j = z;
        return naaVar;
    }

    @Override // la
    public final boolean a(la laVar) {
        if (this != laVar) {
            if (naa.class == laVar.getClass()) {
                naa naaVar = (naa) laVar;
                if (this.j == naaVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, naaVar.g)) {
                            if ((this.l == null) != (naaVar.l == null)) {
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
        if (obj == null || naa.class != obj.getClass()) {
            return false;
        }
        naa naaVar = (naa) obj;
        int i = this.a;
        if (i != naaVar.a) {
            return false;
        }
        if (i == -1 && this.k != naaVar.k) {
            return false;
        }
        if (i == 3) {
            qzc qzcVar = this.c;
            long j = 0;
            if (qzcVar != null) {
                m = qzcVar.id;
            } else {
                p5c p5cVar = this.d;
                m = p5cVar != null ? fj3.m(p5cVar) : 0L;
            }
            qzc qzcVar2 = naaVar.c;
            if (qzcVar2 != null) {
                j = qzcVar2.id;
            } else {
                p5c p5cVar2 = naaVar.d;
                if (p5cVar2 != null) {
                    j = fj3.m(p5cVar2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != naaVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, naaVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, naaVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, naaVar.f) && this.h == naaVar.h && this.i == naaVar.i)) {
            return this.a != 10 || this.p == naaVar.p;
        }
        return false;
    }
}
