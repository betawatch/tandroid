// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class sh1 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new sh1());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        th1 th1Var = (th1) view;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        th1Var.setText(charSequence);
        th1Var.r.setText(charSequence2);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new th1(context, nvbVar);
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
