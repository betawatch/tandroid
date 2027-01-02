// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tw6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dx6 b;

    public /* synthetic */ tw6(dx6 dx6Var, byte b) {
        this.a = b;
        this.b = dx6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dx6 dx6Var = this.b;
        switch (b) {
            case 0:
                dx6Var.dismiss();
                break;
            default:
                if (dx6Var.r.g()) {
                    dx6Var.f.getClass();
                    sx6.j(2);
                }
                dx6Var.dismiss();
                break;
        }
    }
}
