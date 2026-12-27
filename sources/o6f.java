// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class o6f {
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
    public static o6f b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        o6f o6fVar = new o6f();
        o6fVar.a = i;
        o6fVar.b = j;
        o6fVar.c = j2;
        o6fVar.e = str;
        o6fVar.f = str2;
        o6fVar.g = i2;
        o6fVar.h = i3;
        o6fVar.i = j3;
        o6fVar.j = botApp;
        o6fVar.k = z;
        o6fVar.l = str3;
        o6fVar.m = user;
        o6fVar.n = i4;
        o6fVar.o = z2;
        o6fVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                o6fVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                o6fVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return o6fVar;
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        return o6fVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o6f)) {
            return false;
        }
        o6f o6fVar = (o6f) obj;
        if (this.a != o6fVar.a || this.b != o6fVar.b || this.c != o6fVar.c || !TextUtils.equals(this.f, o6fVar.f) || this.g != o6fVar.g || this.h != o6fVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = o6fVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != o6fVar.k || !TextUtils.equals(this.l, o6fVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = o6fVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == o6fVar.n;
    }
}
