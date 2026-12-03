// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qf4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final s87 d;
    public final String e;
    public boolean f;
    public boolean g;

    public qf4(int i, s87 s87Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = s87Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? pe4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? cq1.t(str) : false;
        int i = this.a;
        if (!t) {
            pe4.H(i);
            t = pe4.J(this.b).exists();
        }
        this.f = t;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && pe4.H(i).U(str2)) {
            z = true;
        }
        this.g = z;
    }
}
