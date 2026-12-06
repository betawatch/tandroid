// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ac extends xfc {
    static {
        xfc.h(new ac());
    }

    public static yfc i(int i, int i2, CharSequence charSequence, String str) {
        yfc L = yfc.L(ac.class);
        L.d = i;
        L.A = i2;
        L.k = R.drawable.filled_earn_stars;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ((bc) view).a(yfcVar.A, yfcVar.k, yfcVar.m, yfcVar.n);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new bc(context, nvbVar);
    }
}
