// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class kad {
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
    public static kad b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        kad kadVar = new kad();
        kadVar.a = i;
        kadVar.b = j;
        kadVar.c = j2;
        kadVar.e = str;
        kadVar.f = str2;
        kadVar.g = i2;
        kadVar.h = i3;
        kadVar.i = j3;
        kadVar.j = botApp;
        kadVar.k = z;
        kadVar.l = str3;
        kadVar.m = user;
        kadVar.n = i4;
        kadVar.o = z2;
        kadVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                kadVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                kadVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return kadVar;
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        return kadVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kad)) {
            return false;
        }
        kad kadVar = (kad) obj;
        if (this.a != kadVar.a || this.b != kadVar.b || this.c != kadVar.c || !TextUtils.equals(this.f, kadVar.f) || this.g != kadVar.g || this.h != kadVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = kadVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != kadVar.k || !TextUtils.equals(this.l, kadVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = kadVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == kadVar.n;
    }
}
