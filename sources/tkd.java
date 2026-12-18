// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tkd {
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
    public static tkd b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        tkd tkdVar = new tkd();
        tkdVar.a = i;
        tkdVar.b = j;
        tkdVar.c = j2;
        tkdVar.e = str;
        tkdVar.f = str2;
        tkdVar.g = i2;
        tkdVar.h = i3;
        tkdVar.i = j3;
        tkdVar.j = botApp;
        tkdVar.k = z;
        tkdVar.l = str3;
        tkdVar.m = user;
        tkdVar.n = i4;
        tkdVar.o = z2;
        tkdVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                tkdVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                tkdVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return tkdVar;
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        return tkdVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tkd)) {
            return false;
        }
        tkd tkdVar = (tkd) obj;
        if (this.a != tkdVar.a || this.b != tkdVar.b || this.c != tkdVar.c || !TextUtils.equals(this.f, tkdVar.f) || this.g != tkdVar.g || this.h != tkdVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = tkdVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != tkdVar.k || !TextUtils.equals(this.l, tkdVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = tkdVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == tkdVar.n;
    }
}
