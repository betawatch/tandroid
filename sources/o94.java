// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o94 extends xfc {
    static {
        xfc.h(new o94());
    }

    public static yfc i(String str, CharSequence charSequence, int i) {
        yfc L = yfc.L(o94.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((p94) view).a(yfcVar.A, yfcVar.m, yfcVar.n);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new p94(0, nvbVar, context);
    }
}
