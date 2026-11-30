// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln4 b;

    public /* synthetic */ bn4(ln4 ln4Var, byte b) {
        this.a = b;
        this.b = ln4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ln4 ln4Var = this.b;
        switch (b) {
            case 0:
                ln4Var.f();
                break;
            case 1:
                ln4Var.f();
                break;
            default:
                ln4Var.f();
                break;
        }
    }
}
