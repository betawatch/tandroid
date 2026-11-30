// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class u3d {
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
    public static u3d b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        u3d u3dVar = new u3d();
        u3dVar.a = i;
        u3dVar.b = j;
        u3dVar.c = j2;
        u3dVar.e = str;
        u3dVar.f = str2;
        u3dVar.g = i2;
        u3dVar.h = i3;
        u3dVar.i = j3;
        u3dVar.j = botApp;
        u3dVar.k = z;
        u3dVar.l = str3;
        u3dVar.m = user;
        u3dVar.n = i4;
        u3dVar.o = z2;
        u3dVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                u3dVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                u3dVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return u3dVar;
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        return u3dVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u3d)) {
            return false;
        }
        u3d u3dVar = (u3d) obj;
        if (this.a != u3dVar.a || this.b != u3dVar.b || this.c != u3dVar.c || !TextUtils.equals(this.f, u3dVar.f) || this.g != u3dVar.g || this.h != u3dVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = u3dVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != u3dVar.k || !TextUtils.equals(this.l, u3dVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = u3dVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == u3dVar.n;
    }
}
