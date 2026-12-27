// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yu4 b;

    public /* synthetic */ ou4(yu4 yu4Var, byte b) {
        this.a = b;
        this.b = yu4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yu4 yu4Var = this.b;
        switch (b) {
            case 0:
                yu4Var.f();
                break;
            case 1:
                yu4Var.f();
                break;
            default:
                yu4Var.f();
                break;
        }
    }
}
