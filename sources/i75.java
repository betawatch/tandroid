// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class i75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm7 b;

    public /* synthetic */ i75(qm7 qm7Var, byte b) {
        this.a = b;
        this.b = qm7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qm7 qm7Var = this.b;
        switch (b) {
            case 0:
                qm7Var.dismiss();
                break;
            default:
                qm7Var.dismiss();
                break;
        }
    }
}
