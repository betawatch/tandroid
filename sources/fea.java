// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fea implements View.OnClickListener {
    public final /* synthetic */ j01 a;

    public fea(j01 j01Var) {
        this.a = j01Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gea geaVar = (gea) this.a.d;
        for (int i = 0; i < geaVar.e.size(); i++) {
            fi7 fi7Var = (fi7) geaVar.e.get(i);
            boolean z = geaVar.L;
            int i2 = hwc.w0;
            if (z) {
                ok4.I(k5.a(i2).a).g(fi7Var.I0());
            } else {
                ok4.I(k5.a(i2).a).a0(fi7Var.I0(), fi7Var, 0, 0);
                ix3.q(geaVar.d).y();
            }
        }
        geaVar.d(true);
    }
}
