// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ud4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final y57 d;
    public final String e;
    public boolean f;
    public boolean g;

    public ud4(int i, y57 y57Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = y57Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? tc4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? dp1.t(str) : false;
        int i = this.a;
        if (!t) {
            tc4.H(i);
            t = tc4.J(this.b).exists();
        }
        this.f = t;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && tc4.H(i).T(str2)) {
            z = true;
        }
        this.g = z;
    }
}
