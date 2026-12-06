// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class t7d {
    public int a;
    public long b;
    public long c;
    public long d;
    public String e;
    public String f;
    public int g;
    public int h;
    public long i;
    public TLRPC.BotApp j;
    public boolean k;
    public String l;
    public TLRPC.User m;
    public byte n;
    public boolean o;
    public boolean p;
    public TLObject q;
    public long r;

    /* JADX WARN: Multi-variable type inference failed */
    public static t7d b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        t7d t7dVar = new t7d();
        t7dVar.a = i;
        t7dVar.b = j;
        t7dVar.c = j2;
        t7dVar.e = str;
        t7dVar.f = str2;
        t7dVar.g = i2;
        t7dVar.h = i3;
        t7dVar.i = j3;
        t7dVar.j = botApp;
        t7dVar.k = z;
        t7dVar.l = str3;
        t7dVar.m = user;
        t7dVar.n = i4;
        t7dVar.o = z2;
        t7dVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                t7dVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                t7dVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return t7dVar;
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        return t7dVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t7d)) {
            return false;
        }
        t7d t7dVar = (t7d) obj;
        if (this.a != t7dVar.a || this.b != t7dVar.b || this.c != t7dVar.c || !TextUtils.equals(this.f, t7dVar.f) || this.g != t7dVar.g || this.h != t7dVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = t7dVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != t7dVar.k || !TextUtils.equals(this.l, t7dVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = t7dVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == t7dVar.n;
    }
}
