// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sl4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final fi7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public sl4(int i, fi7 fi7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = fi7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? ok4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? ds1.t(str) : false;
        int i = this.a;
        if (!t) {
            ok4.I(i);
            t = ok4.L(this.b).exists();
        }
        this.f = t;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && ok4.I(i).V(str2)) {
            z = true;
        }
        this.g = z;
    }
}
