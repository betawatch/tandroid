// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class sdd {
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
    public static sdd b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        sdd sddVar = new sdd();
        sddVar.a = i;
        sddVar.b = j;
        sddVar.c = j2;
        sddVar.e = str;
        sddVar.f = str2;
        sddVar.g = i2;
        sddVar.h = i3;
        sddVar.i = j3;
        sddVar.j = botApp;
        sddVar.k = z;
        sddVar.l = str3;
        sddVar.m = user;
        sddVar.n = i4;
        sddVar.o = z2;
        sddVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                sddVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                sddVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return sddVar;
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        return sddVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sdd)) {
            return false;
        }
        sdd sddVar = (sdd) obj;
        if (this.a != sddVar.a || this.b != sddVar.b || this.c != sddVar.c || !TextUtils.equals(this.f, sddVar.f) || this.g != sddVar.g || this.h != sddVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = sddVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != sddVar.k || !TextUtils.equals(this.l, sddVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = sddVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == sddVar.n;
    }
}
