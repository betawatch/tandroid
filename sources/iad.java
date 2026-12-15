// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class iad {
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
    public static iad b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        iad iadVar = new iad();
        iadVar.a = i;
        iadVar.b = j;
        iadVar.c = j2;
        iadVar.e = str;
        iadVar.f = str2;
        iadVar.g = i2;
        iadVar.h = i3;
        iadVar.i = j3;
        iadVar.j = botApp;
        iadVar.k = z;
        iadVar.l = str3;
        iadVar.m = user;
        iadVar.n = i4;
        iadVar.o = z2;
        iadVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                iadVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                iadVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return iadVar;
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        return iadVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iad)) {
            return false;
        }
        iad iadVar = (iad) obj;
        if (this.a != iadVar.a || this.b != iadVar.b || this.c != iadVar.c || !TextUtils.equals(this.f, iadVar.f) || this.g != iadVar.g || this.h != iadVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = iadVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != iadVar.k || !TextUtils.equals(this.l, iadVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = iadVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == iadVar.n;
    }
}
