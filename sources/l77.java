// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l77 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v77 b;

    public /* synthetic */ l77(v77 v77Var, byte b) {
        this.a = b;
        this.b = v77Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        v77 v77Var = this.b;
        switch (b) {
            case 0:
                v77Var.dismiss();
                break;
            default:
                if (v77Var.r.g()) {
                    v77Var.f.getClass();
                    j87.j(2);
                }
                v77Var.dismiss();
                break;
        }
    }
}
