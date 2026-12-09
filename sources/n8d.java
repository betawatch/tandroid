// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class n8d {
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
    public static n8d b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        n8d n8dVar = new n8d();
        n8dVar.a = i;
        n8dVar.b = j;
        n8dVar.c = j2;
        n8dVar.e = str;
        n8dVar.f = str2;
        n8dVar.g = i2;
        n8dVar.h = i3;
        n8dVar.i = j3;
        n8dVar.j = botApp;
        n8dVar.k = z;
        n8dVar.l = str3;
        n8dVar.m = user;
        n8dVar.n = i4;
        n8dVar.o = z2;
        n8dVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                n8dVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                n8dVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return n8dVar;
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        return n8dVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n8d)) {
            return false;
        }
        n8d n8dVar = (n8d) obj;
        if (this.a != n8dVar.a || this.b != n8dVar.b || this.c != n8dVar.c || !TextUtils.equals(this.f, n8dVar.f) || this.g != n8dVar.g || this.h != n8dVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = n8dVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != n8dVar.k || !TextUtils.equals(this.l, n8dVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = n8dVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == n8dVar.n;
    }
}
