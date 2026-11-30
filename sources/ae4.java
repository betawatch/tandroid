// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ae4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final a77 d;
    public final String e;
    public boolean f;
    public boolean g;

    public ae4(int i, a77 a77Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = a77Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? zc4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? dp1.t(str) : false;
        int i = this.a;
        if (!t) {
            zc4.H(i);
            t = zc4.J(this.b).exists();
        }
        this.f = t;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && zc4.H(i).T(str2)) {
            z = true;
        }
        this.g = z;
    }
}
