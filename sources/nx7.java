// default package

import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nx7 {
    public final int a;
    public final long b;
    public final boolean c;
    public final String d;
    public final TLRPC.User e;
    public final TLRPC.Chat f;
    public final fw7 g;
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
    public final /* synthetic */ qx7 r;

    /* JADX WARN: Multi-variable type inference failed */
    public nx7(qx7 qx7Var, int i, long j, boolean z, String str, TLRPC.User user, TLRPC.Chat chat, fw7 fw7Var, long j2, String str2, long[] jArr, int i2, Uri uri, int i3, boolean z2, boolean z3, boolean z4, int i4) {
        this.r = qx7Var;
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
        this.g = fw7Var;
        this.b = j;
        this.c = z;
    }

    public final void a() {
        fw7 fw7Var = this.g;
        boolean z = o21.a;
        int i = this.a;
        if (z) {
            StringBuilder l = qs9.l(i, "show dialog notification with id ", " ");
            l.append(this.b);
            l.append(" user=");
            l.append(this.e);
            l.append(" chat=");
            l.append(this.f);
            cg4.l(l.toString());
        }
        try {
            qx7.m0.e(null, i, fw7Var.b());
        } catch (SecurityException e) {
            cg4.g(e, true);
            this.r.P(fw7Var, this.b, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        }
    }
}
