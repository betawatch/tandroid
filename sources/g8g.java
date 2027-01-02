// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class g8g {
    public int a;
    public long b;
    public long c;
    public long d;
    public String e;
    public String f;
    public int g;
    public int h;
    public long i;
    public bgb j;
    public boolean k;
    public String l;
    public w8d m;
    public byte n;
    public boolean o;
    public boolean p;
    public TLObject q;
    public long r;

    /* JADX WARN: Multi-variable type inference failed */
    public static g8g b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, bgb bgbVar, boolean z, String str3, w8d w8dVar, int i4, boolean z2, boolean z3) {
        g8g g8gVar = new g8g();
        g8gVar.a = i;
        g8gVar.b = j;
        g8gVar.c = j2;
        g8gVar.e = str;
        g8gVar.f = str2;
        g8gVar.g = i2;
        g8gVar.h = i3;
        g8gVar.i = j3;
        g8gVar.j = bgbVar;
        g8gVar.k = z;
        g8gVar.l = str3;
        g8gVar.m = w8dVar;
        g8gVar.n = i4;
        g8gVar.o = z2;
        g8gVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                g8gVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                g8gVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return g8gVar;
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        return g8gVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g8g)) {
            return false;
        }
        g8g g8gVar = (g8g) obj;
        if (this.a != g8gVar.a || this.b != g8gVar.b || this.c != g8gVar.c || !TextUtils.equals(this.f, g8gVar.f) || this.g != g8gVar.g || this.h != g8gVar.h) {
            return false;
        }
        bgb bgbVar = this.j;
        long j = bgbVar == null ? 0L : bgbVar.id;
        bgb bgbVar2 = g8gVar.j;
        if (j != (bgbVar2 == null ? 0L : bgbVar2.id) || this.k != g8gVar.k || !TextUtils.equals(this.l, g8gVar.l)) {
            return false;
        }
        w8d w8dVar = this.m;
        long j2 = w8dVar == null ? 0L : w8dVar.id;
        w8d w8dVar2 = g8gVar.m;
        return j2 == (w8dVar2 != null ? w8dVar2.id : 0L) && this.n == g8gVar.n;
    }
}
