// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bc extends xrc {
    static {
        xrc.h(new bc());
    }

    public static yrc i(int i, int i2, CharSequence charSequence, String str) {
        yrc M = yrc.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = R.drawable.filled_earn_stars;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((cc) view).a(yrcVar.A, yrcVar.k, yrcVar.m, yrcVar.n);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new cc(context, z6cVar);
    }
}
