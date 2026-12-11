// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class e8d {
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
    public static e8d b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        e8d e8dVar = new e8d();
        e8dVar.a = i;
        e8dVar.b = j;
        e8dVar.c = j2;
        e8dVar.e = str;
        e8dVar.f = str2;
        e8dVar.g = i2;
        e8dVar.h = i3;
        e8dVar.i = j3;
        e8dVar.j = botApp;
        e8dVar.k = z;
        e8dVar.l = str3;
        e8dVar.m = user;
        e8dVar.n = i4;
        e8dVar.o = z2;
        e8dVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                e8dVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                e8dVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return e8dVar;
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        return e8dVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e8d)) {
            return false;
        }
        e8d e8dVar = (e8d) obj;
        if (this.a != e8dVar.a || this.b != e8dVar.b || this.c != e8dVar.c || !TextUtils.equals(this.f, e8dVar.f) || this.g != e8dVar.g || this.h != e8dVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = e8dVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != e8dVar.k || !TextUtils.equals(this.l, e8dVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = e8dVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == e8dVar.n;
    }
}
