// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class rw7 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new rw7());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        sw7 sw7Var = (sw7) view;
        sw7Var.a(zaeVar.d, zaeVar.A, (vqb) zaeVar.H);
        sw7Var.b(zaeVar.e, false);
        boolean z2 = zaeVar.f;
        if (sw7Var.h != z2) {
            sw7Var.h = z2;
            sw7Var.J.a(z2);
            sw7Var.invalidate();
        }
        sw7Var.setOnCheckboxClick(zaeVar.E);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new sw7(context, bqdVar);
    }
}
