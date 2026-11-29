// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class n2d {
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
    public static n2d b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        n2d n2dVar = new n2d();
        n2dVar.a = i;
        n2dVar.b = j;
        n2dVar.c = j2;
        n2dVar.e = str;
        n2dVar.f = str2;
        n2dVar.g = i2;
        n2dVar.h = i3;
        n2dVar.i = j3;
        n2dVar.j = botApp;
        n2dVar.k = z;
        n2dVar.l = str3;
        n2dVar.m = user;
        n2dVar.n = i4;
        n2dVar.o = z2;
        n2dVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                n2dVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                n2dVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return n2dVar;
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        return n2dVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n2d)) {
            return false;
        }
        n2d n2dVar = (n2d) obj;
        if (this.a != n2dVar.a || this.b != n2dVar.b || this.c != n2dVar.c || !TextUtils.equals(this.f, n2dVar.f) || this.g != n2dVar.g || this.h != n2dVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = n2dVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != n2dVar.k || !TextUtils.equals(this.l, n2dVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = n2dVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == n2dVar.n;
    }
}
