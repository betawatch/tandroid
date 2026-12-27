// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b87 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l87 b;

    public /* synthetic */ b87(l87 l87Var, byte b) {
        this.a = b;
        this.b = l87Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        l87 l87Var = this.b;
        switch (b) {
            case 0:
                l87Var.dismiss();
                break;
            default:
                if (l87Var.r.g()) {
                    l87Var.f.getClass();
                    z87.j(2);
                }
                l87Var.dismiss();
                break;
        }
    }
}
