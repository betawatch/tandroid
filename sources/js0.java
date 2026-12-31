// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class js0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs0 b;

    public /* synthetic */ js0(qs0 qs0Var, byte b) {
        this.a = b;
        this.b = qs0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qs0 qs0Var = this.b;
        switch (b) {
            case 0:
                rja rjaVar = qs0Var.J;
                f8b f8bVar = qs0Var.a;
                rjaVar.a(f8bVar == null ? "" : f8bVar.E);
                break;
            default:
                qs0Var.J.b(qs0Var.a.E);
                break;
        }
    }
}
