// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class amd {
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
    public static amd b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        amd amdVar = new amd();
        amdVar.a = i;
        amdVar.b = j;
        amdVar.c = j2;
        amdVar.e = str;
        amdVar.f = str2;
        amdVar.g = i2;
        amdVar.h = i3;
        amdVar.i = j3;
        amdVar.j = botApp;
        amdVar.k = z;
        amdVar.l = str3;
        amdVar.m = user;
        amdVar.n = i4;
        amdVar.o = z2;
        amdVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                amdVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                amdVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return amdVar;
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        return amdVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof amd)) {
            return false;
        }
        amd amdVar = (amd) obj;
        if (this.a != amdVar.a || this.b != amdVar.b || this.c != amdVar.c || !TextUtils.equals(this.f, amdVar.f) || this.g != amdVar.g || this.h != amdVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = amdVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != amdVar.k || !TextUtils.equals(this.l, amdVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = amdVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == amdVar.n;
    }
}
