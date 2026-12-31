// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class m8g {
    public int a;
    public long b;
    public long c;
    public long d;
    public String e;
    public String f;
    public int g;
    public int h;
    public long i;
    public jlb j;
    public boolean k;
    public String l;
    public s8d m;
    public byte n;
    public boolean o;
    public boolean p;
    public TLObject q;
    public long r;

    /* JADX WARN: Multi-variable type inference failed */
    public static m8g b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, jlb jlbVar, boolean z, String str3, s8d s8dVar, int i4, boolean z2, boolean z3) {
        m8g m8gVar = new m8g();
        m8gVar.a = i;
        m8gVar.b = j;
        m8gVar.c = j2;
        m8gVar.e = str;
        m8gVar.f = str2;
        m8gVar.g = i2;
        m8gVar.h = i3;
        m8gVar.i = j3;
        m8gVar.j = jlbVar;
        m8gVar.k = z;
        m8gVar.l = str3;
        m8gVar.m = s8dVar;
        m8gVar.n = i4;
        m8gVar.o = z2;
        m8gVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                m8gVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                m8gVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return m8gVar;
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        return m8gVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m8g)) {
            return false;
        }
        m8g m8gVar = (m8g) obj;
        if (this.a != m8gVar.a || this.b != m8gVar.b || this.c != m8gVar.c || !TextUtils.equals(this.f, m8gVar.f) || this.g != m8gVar.g || this.h != m8gVar.h) {
            return false;
        }
        jlb jlbVar = this.j;
        long j = jlbVar == null ? 0L : jlbVar.id;
        jlb jlbVar2 = m8gVar.j;
        if (j != (jlbVar2 == null ? 0L : jlbVar2.id) || this.k != m8gVar.k || !TextUtils.equals(this.l, m8gVar.l)) {
            return false;
        }
        s8d s8dVar = this.m;
        long j2 = s8dVar == null ? 0L : s8dVar.id;
        s8d s8dVar2 = m8gVar.m;
        return j2 == (s8dVar2 != null ? s8dVar2.id : 0L) && this.n == m8gVar.n;
    }
}
