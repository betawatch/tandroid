// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ig4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final ca7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public ig4(int i, ca7 ca7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = ca7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? gf4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean u = str != null ? kq1.u(str) : false;
        int i = this.a;
        if (!u) {
            gf4.H(i);
            u = gf4.K(this.b).exists();
        }
        this.f = u;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && gf4.H(i).U(str2)) {
            z = true;
        }
        this.g = z;
    }
}
