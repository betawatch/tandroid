// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class th4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final dc7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public th4(int i, dc7 dc7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = dc7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? pg4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean u = str != null ? oq1.u(str) : false;
        int i = this.a;
        if (!u) {
            pg4.I(i);
            u = pg4.L(this.b).exists();
        }
        this.f = u;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && pg4.I(i).V(str2)) {
            z = true;
        }
        this.g = z;
    }
}
