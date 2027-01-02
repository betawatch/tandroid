// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo7 b;

    public /* synthetic */ cn7(eo7 eo7Var, byte b) {
        this.a = b;
        this.b = eo7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        eo7 eo7Var = this.b;
        switch (b) {
            case 0:
                eo7Var.k1();
                break;
            default:
                eo7Var.finishPreviewFragment();
                break;
        }
    }
}
