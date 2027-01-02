// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx9 b;

    public /* synthetic */ tx9(yx9 yx9Var, byte b) {
        this.a = b;
        this.b = yx9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yx9 yx9Var = this.b;
        switch (b) {
            case 0:
                if (yx9Var.d0 == null) {
                    yx9Var.dismiss();
                    break;
                }
                break;
            default:
                yx9Var.dismiss();
                break;
        }
    }
}
