// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c8 b;

    public /* synthetic */ c7(c8 c8Var, byte b) {
        this.a = b;
        this.b = c8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        c8 c8Var = this.b;
        switch (b) {
            case 0:
                c8Var.b();
                break;
            default:
                c8Var.b();
                break;
        }
    }
}
