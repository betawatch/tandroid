// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final pa7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public jg4(int i, pa7 pa7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = pa7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? hf4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean u = str != null ? nq1.u(str) : false;
        int i = this.a;
        if (!u) {
            hf4.H(i);
            u = hf4.K(this.b).exists();
        }
        this.f = u;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && hf4.H(i).U(str2)) {
            z = true;
        }
        this.g = z;
    }
}
