// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class h85 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r85 b;

    public /* synthetic */ h85(r85 r85Var, byte b) {
        this.a = b;
        this.b = r85Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        r85 r85Var = this.b;
        switch (b) {
            case 0:
                if (!r85Var.a() && !r85Var.d) {
                    r85Var.d = false;
                    if (!r85Var.f) {
                        r85Var.f = true;
                        r85Var.b.c();
                    }
                    if (!r85Var.e) {
                        r85Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!r85Var.a() && !r85Var.d) {
                    r85Var.d = false;
                    if (!r85Var.f) {
                        r85Var.f = true;
                        r85Var.b.c();
                    }
                    if (!r85Var.e) {
                        r85Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
