// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sh4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final xa7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public sh4(int i, xa7 xa7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = xa7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? og4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean u = str != null ? mq1.u(str) : false;
        int i = this.a;
        if (!u) {
            og4.I(i);
            u = og4.L(this.b).exists();
        }
        this.f = u;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && og4.I(i).V(str2)) {
            z = true;
        }
        this.g = z;
    }
}
