// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n75 b;

    public /* synthetic */ d75(n75 n75Var, byte b) {
        this.a = b;
        this.b = n75Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        n75 n75Var = this.b;
        switch (b) {
            case 0:
                if (!n75Var.a() && !n75Var.d) {
                    n75Var.d = false;
                    if (!n75Var.f) {
                        n75Var.f = true;
                        n75Var.b.c();
                    }
                    if (!n75Var.e) {
                        n75Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!n75Var.a() && !n75Var.d) {
                    n75Var.d = false;
                    if (!n75Var.f) {
                        n75Var.f = true;
                        n75Var.b.c();
                    }
                    if (!n75Var.e) {
                        n75Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
