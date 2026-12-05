// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class m7d {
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
    public static m7d b(int i, long j, long j2, String str, String str2, int i2, int i3, long j3, TLRPC.BotApp botApp, boolean z, String str3, TLRPC.User user, int i4, boolean z2, boolean z3) {
        m7d m7dVar = new m7d();
        m7dVar.a = i;
        m7dVar.b = j;
        m7dVar.c = j2;
        m7dVar.e = str;
        m7dVar.f = str2;
        m7dVar.g = i2;
        m7dVar.h = i3;
        m7dVar.i = j3;
        m7dVar.j = botApp;
        m7dVar.k = z;
        m7dVar.l = str3;
        m7dVar.m = user;
        m7dVar.n = i4;
        m7dVar.o = z2;
        m7dVar.p = z3;
        if (!z2 && !z3 && !TextUtils.isEmpty(str2)) {
            try {
                Uri parse = Uri.parse(str2);
                m7dVar.o = TextUtils.equals(parse.getQueryParameter("mode"), "compact");
                m7dVar.p = TextUtils.equals(parse.getQueryParameter("mode"), "fullscreen");
                return m7dVar;
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        return m7dVar;
    }

    public final void a(TLObject tLObject) {
        this.q = tLObject;
        this.r = System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m7d)) {
            return false;
        }
        m7d m7dVar = (m7d) obj;
        if (this.a != m7dVar.a || this.b != m7dVar.b || this.c != m7dVar.c || !TextUtils.equals(this.f, m7dVar.f) || this.g != m7dVar.g || this.h != m7dVar.h) {
            return false;
        }
        TLRPC.BotApp botApp = this.j;
        long j = botApp == null ? 0L : botApp.id;
        TLRPC.BotApp botApp2 = m7dVar.j;
        if (j != (botApp2 == null ? 0L : botApp2.id) || this.k != m7dVar.k || !TextUtils.equals(this.l, m7dVar.l)) {
            return false;
        }
        TLRPC.User user = this.m;
        long j2 = user == null ? 0L : user.id;
        TLRPC.User user2 = m7dVar.m;
        return j2 == (user2 != null ? user2.id : 0L) && this.n == m7dVar.n;
    }
}
