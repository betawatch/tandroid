// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kl4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final hh7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public kl4(int i, hh7 hh7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = hh7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? gk4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? wr1.t(str) : false;
        int i = this.a;
        if (!t) {
            gk4.I(i);
            t = gk4.L(this.b).exists();
        }
        this.f = t;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && gk4.I(i).V(str2)) {
            z = true;
        }
        this.g = z;
    }
}
