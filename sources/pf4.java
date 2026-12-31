// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pf4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final z77 d;
    public final String e;
    public boolean f;
    public boolean g;

    public pf4(int i, z77 z77Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = z77Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? le4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean u = str != null ? vp1.u(str) : false;
        int i = this.a;
        if (!u) {
            le4.I(i);
            u = le4.L(this.b).exists();
        }
        this.f = u;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && le4.I(i).V(str2)) {
            z = true;
        }
        this.g = z;
    }
}
