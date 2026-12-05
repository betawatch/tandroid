// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final e97 d;
    public final String e;
    public boolean f;
    public boolean g;

    public bg4(int i, e97 e97Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = e97Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? ze4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean u = str != null ? cq1.u(str) : false;
        int i = this.a;
        if (!u) {
            ze4.H(i);
            u = ze4.K(this.b).exists();
        }
        this.f = u;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && ze4.H(i).U(str2)) {
            z = true;
        }
        this.g = z;
    }
}
