// default package

import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i6a extends na {
    public s8d c;
    public h4c d;
    public qjd e;
    public String f;
    public String g;
    public byte h;
    public int i;
    public boolean j;
    public int k;
    public kpe l;
    public kpe m;
    public lif n;
    public lif o;
    public View p;

    public i6a(int i, boolean z) {
        super(i, z);
        this.k = -1;
    }

    public static i6a b(String str) {
        i6a i6aVar = new i6a(8, false);
        i6aVar.f = str;
        return i6aVar;
    }

    public static i6a c(s8d s8dVar, boolean z) {
        i6a i6aVar = new i6a(3, true);
        i6aVar.c = s8dVar;
        i6aVar.d = null;
        i6aVar.j = z;
        return i6aVar;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this != naVar) {
            if (i6a.class == naVar.getClass()) {
                i6a i6aVar = (i6a) naVar;
                if (this.j == i6aVar.j) {
                    if (this.a == 8) {
                        if (TextUtils.equals(this.g, i6aVar.g)) {
                            if ((this.l == null) != (i6aVar.l == null)) {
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
        if (obj == null || i6a.class != obj.getClass()) {
            return false;
        }
        i6a i6aVar = (i6a) obj;
        int i = this.a;
        if (i != i6aVar.a) {
            return false;
        }
        if (i == -1 && this.k != i6aVar.k) {
            return false;
        }
        if (i == 3) {
            s8d s8dVar = this.c;
            long j = 0;
            if (s8dVar != null) {
                m = s8dVar.id;
            } else {
                h4c h4cVar = this.d;
                m = h4cVar != null ? nth.m(h4cVar) : 0L;
            }
            s8d s8dVar2 = i6aVar.c;
            if (s8dVar2 != null) {
                j = s8dVar2.id;
            } else {
                h4c h4cVar2 = i6aVar.d;
                if (h4cVar2 != null) {
                    j = nth.m(h4cVar2);
                }
            }
            if (m != j) {
                return false;
            }
        }
        int i2 = this.a;
        if (i2 == 6 && this.e != i6aVar.e) {
            return false;
        }
        if (i2 == 7 && !TextUtils.equals(this.f, i6aVar.f)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.f, i6aVar.f)) {
            return false;
        }
        if (this.a != 9 || (TextUtils.equals(this.f, i6aVar.f) && this.h == i6aVar.h && this.i == i6aVar.i)) {
            return this.a != 10 || this.p == i6aVar.p;
        }
        return false;
    }
}
