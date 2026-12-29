// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class t0g {
    public int a;
    public long b;
    public long c;
    public long d;
    public String e;
    public String f;
    public int g;
    public int h;
    public long i;
    public qsb j;
    public boolean k;
    public String l;
    public k2d m;
    public byte n;
    public boolean o;
    public boolean p;
    public TLObject q;
    public long r;

    /* JADX WARN: Multi-variable type inference failed */
    public static t0g b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, qsb qsbVar, boolean z, String str3, k2d k2dVar, int i4, boolean z2, boolean z3) {
        t0g t0gVar = new t0g();
        t0gVar.a = i;
        t0gVar.b = j;
        t0gVar.c = j2;
        t0gVar.e = str;
        t0gVar.f = str2;
        t0gVar.g = i2;
        t0gVar.h = i3;
        t0gVar.i = j3;
        t0gVar.j = qsbVar;
        t0gVar.k = z;
        t0gVar.l = str3;
        t0gVar.m = k2dVar;
        t0gVar.n = i4;
        t0gVar.o = z2;
        t0gVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                t0gVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                t0gVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return t0gVar;
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        return t0gVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t0g)) {
            return false;
        }
        t0g t0gVar = (t0g) obj;
        if (this.a != t0gVar.a || this.b != t0gVar.b || this.c != t0gVar.c || !TextUtils.equals(this.f, t0gVar.f) || this.g != t0gVar.g || this.h != t0gVar.h) {
            return false;
        }
        qsb qsbVar = this.j;
        long j = qsbVar == null ? 0L : qsbVar.id;
        qsb qsbVar2 = t0gVar.j;
        if (j != (qsbVar2 == null ? 0L : qsbVar2.id) || this.k != t0gVar.k || !TextUtils.equals(this.l, t0gVar.l)) {
            return false;
        }
        k2d k2dVar = this.m;
        long j2 = k2dVar == null ? 0L : k2dVar.id;
        k2d k2dVar2 = t0gVar.m;
        return j2 == (k2dVar2 != null ? k2dVar2.id : 0L) && this.n == t0gVar.n;
    }
}
