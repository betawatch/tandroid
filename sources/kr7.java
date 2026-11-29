// default package

import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kr7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final String d;
    public final TLRPC.User e;
    public final TLRPC.Chat f;
    public final bq7 g;
    public final /* synthetic */ long h;
    public final /* synthetic */ String i;
    public final /* synthetic */ long[] j;
    public final /* synthetic */ int k;
    public final /* synthetic */ Uri l;
    public final /* synthetic */ byte m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ byte q;
    public final /* synthetic */ nr7 r;

    /* JADX WARN: Multi-variable type inference failed */
    public kr7(nr7 nr7Var, int i, long j, boolean z, String str, TLRPC.User user, TLRPC.Chat chat, bq7 bq7Var, long j2, String str2, long[] jArr, int i2, Uri uri, int i3, boolean z2, boolean z3, boolean z4, int i4) {
        this.r = nr7Var;
        this.h = j2;
        this.i = str2;
        this.j = jArr;
        this.k = i2;
        this.l = uri;
        this.m = i3;
        this.n = z2;
        this.o = z3;
        this.p = z4;
        this.q = i4;
        this.a = i;
        this.d = str;
        this.e = user;
        this.f = chat;
        this.g = bq7Var;
        this.b = j;
        this.c = z;
    }

    public final void a() {
        bq7 bq7Var = this.g;
        boolean z = f21.a;
        int i = this.a;
        if (z) {
            StringBuilder m = mk9.m(i, "show dialog notification with id ", " ");
            m.append(this.b);
            m.append(" user=");
            m.append(this.e);
            m.append(" chat=");
            m.append(this.f);
            fd4.l(m.toString());
        }
        try {
            nr7.m0.e(null, i, bq7Var.b());
        } catch (SecurityException e) {
            fd4.g(e, true);
            this.r.P(bq7Var, this.b, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        }
    }
}
