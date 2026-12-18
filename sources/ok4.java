// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ok4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final ug7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public ok4(int i, ug7 ug7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = ug7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? kj4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? fr1.t(str) : false;
        int i = this.a;
        if (!t) {
            kj4.H(i);
            t = kj4.K(this.b).exists();
        }
        this.f = t;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && kj4.H(i).U(str2)) {
            z = true;
        }
        this.g = z;
    }
}
