// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ql4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final qh7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public ql4(int i, qh7 qh7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = qh7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? mk4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z = false;
        String str = this.c;
        boolean t = str != null ? bs1.t(str) : false;
        int i = this.a;
        if (!t) {
            mk4.I(i);
            t = mk4.L(this.b).exists();
        }
        this.f = t;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && mk4.I(i).V(str2)) {
            z = true;
        }
        this.g = z;
    }
}
