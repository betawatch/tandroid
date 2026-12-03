// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class sf4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final u87 d;
    public final String e;
    public boolean f;
    public boolean g;

    public sf4(int i, u87 u87Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = u87Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? qe4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? dq1.t(str) : false;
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
