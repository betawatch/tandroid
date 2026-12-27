// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ll4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final vh7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public ll4(int i, vh7 vh7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = vh7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? hk4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? xr1.t(str) : false;
        int i = this.a;
        if (!t) {
            hk4.I(i);
            t = hk4.L(this.b).exists();
        }
        this.f = t;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && hk4.I(i).V(str2)) {
            z = true;
        }
        this.g = z;
    }
}
