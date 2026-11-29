// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class be4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final s67 d;
    public final String e;
    public boolean f;
    public boolean g;

    public be4(int i, s67 s67Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = s67Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? ad4.r(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? bq1.t(str) : false;
        int i = this.a;
        if (!t) {
            ad4.G(i);
            t = ad4.I(this.b).exists();
        }
        this.f = t;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && ad4.G(i).S(str2)) {
            z = true;
        }
        this.g = z;
    }
}
