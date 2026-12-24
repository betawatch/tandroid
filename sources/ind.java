// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ind {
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
    public static ind b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        ind indVar = new ind();
        indVar.a = i;
        indVar.b = j;
        indVar.c = j2;
        indVar.e = str;
        indVar.f = str2;
        indVar.g = i2;
        indVar.h = i3;
        indVar.i = j3;
        indVar.j = botApp;
        indVar.k = z;
        indVar.l = str3;
        indVar.m = user;
        indVar.n = i4;
        indVar.o = z2;
        indVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                indVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                indVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return indVar;
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        return indVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ind)) {
            return false;
        }
        ind indVar = (ind) obj;
        if (this.a != indVar.a || this.b != indVar.b || this.c != indVar.c || !TextUtils.equals(this.f, indVar.f) || this.g != indVar.g || this.h != indVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = indVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != indVar.k || !TextUtils.equals(this.l, indVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = indVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == indVar.n;
    }
}
