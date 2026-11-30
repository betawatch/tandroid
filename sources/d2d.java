// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class d2d {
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
    public static d2d b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        d2d d2dVar = new d2d();
        d2dVar.a = i;
        d2dVar.b = j;
        d2dVar.c = j2;
        d2dVar.e = str;
        d2dVar.f = str2;
        d2dVar.g = i2;
        d2dVar.h = i3;
        d2dVar.i = j3;
        d2dVar.j = botApp;
        d2dVar.k = z;
        d2dVar.l = str3;
        d2dVar.m = user;
        d2dVar.n = i4;
        d2dVar.o = z2;
        d2dVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                d2dVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                d2dVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return d2dVar;
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        return d2dVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d2d)) {
            return false;
        }
        d2d d2dVar = (d2d) obj;
        if (this.a != d2dVar.a || this.b != d2dVar.b || this.c != d2dVar.c || !TextUtils.equals(this.f, d2dVar.f) || this.g != d2dVar.g || this.h != d2dVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = d2dVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != d2dVar.k || !TextUtils.equals(this.l, d2dVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = d2dVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == d2dVar.n;
    }
}
