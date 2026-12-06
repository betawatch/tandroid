// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j32 extends xfc {
    static {
        xfc.h(new j32());
    }

    public static yfc i(CharSequence charSequence, String str) {
        yfc L = yfc.L(j32.class);
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        k32 k32Var = (k32) view;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        k32Var.b.setText(charSequence);
        k32Var.c.setText(charSequence2);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new k32(context, nvbVar);
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
