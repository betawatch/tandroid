// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q65 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s65 b;

    public /* synthetic */ q65(s65 s65Var, byte b) {
        this.a = b;
        this.b = s65Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        s65 s65Var = this.b;
        switch (b) {
            case 0:
                s65Var.c(null);
                break;
            default:
                s65Var.d();
                break;
        }
    }
}
