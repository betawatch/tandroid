// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bz6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz6 b;

    public /* synthetic */ bz6(lz6 lz6Var, byte b) {
        this.a = b;
        this.b = lz6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lz6 lz6Var = this.b;
        switch (b) {
            case 0:
                lz6Var.dismiss();
                break;
            default:
                if (lz6Var.r.g()) {
                    lz6Var.f.getClass();
                    zz6.j(2);
                }
                lz6Var.dismiss();
                break;
        }
    }
}
