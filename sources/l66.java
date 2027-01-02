// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l66 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s66 b;

    public /* synthetic */ l66(s66 s66Var, byte b) {
        this.a = b;
        this.b = s66Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        s66 s66Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = s66Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                s66Var.r.p();
                break;
            case 1:
                s66Var.g();
                break;
            case 2:
                o8 o8Var2 = s66Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                s66Var.d();
                break;
            default:
                s66Var.r.C();
                break;
        }
    }
}
