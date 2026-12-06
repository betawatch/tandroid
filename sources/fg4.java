// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final k97 d;
    public final String e;
    public boolean f;
    public boolean g;

    public fg4(int i, k97 k97Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = k97Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? df4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean u = str != null ? iq1.u(str) : false;
        int i = this.a;
        if (!u) {
            df4.H(i);
            u = df4.K(this.b).exists();
        }
        this.f = u;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && df4.H(i).U(str2)) {
            z = true;
        }
        this.g = z;
    }
}
