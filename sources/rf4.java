// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class rf4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final t87 d;
    public final String e;
    public boolean f;
    public boolean g;

    public rf4(int i, t87 t87Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = t87Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? qe4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? cq1.t(str) : false;
        int i = this.a;
        if (!t) {
            qe4.H(i);
            t = qe4.J(this.b).exists();
        }
        this.f = t;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && qe4.H(i).U(str2)) {
            z = true;
        }
        this.g = z;
    }
}
