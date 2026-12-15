// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class mad {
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
    public static mad b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        mad madVar = new mad();
        madVar.a = i;
        madVar.b = j;
        madVar.c = j2;
        madVar.e = str;
        madVar.f = str2;
        madVar.g = i2;
        madVar.h = i3;
        madVar.i = j3;
        madVar.j = botApp;
        madVar.k = z;
        madVar.l = str3;
        madVar.m = user;
        madVar.n = i4;
        madVar.o = z2;
        madVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                madVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                madVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return madVar;
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        return madVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mad)) {
            return false;
        }
        mad madVar = (mad) obj;
        if (this.a != madVar.a || this.b != madVar.b || this.c != madVar.c || !TextUtils.equals(this.f, madVar.f) || this.g != madVar.g || this.h != madVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = madVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != madVar.k || !TextUtils.equals(this.l, madVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = madVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == madVar.n;
    }
}
