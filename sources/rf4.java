// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
