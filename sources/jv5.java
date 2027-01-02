// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ jv5(uv5 uv5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = uv5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        uv5 uv5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (uv5Var.Q) {
                    uv5Var.v();
                    break;
                }
                break;
            case 1:
                uv5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -uv5Var.R;
                    uv5Var.R = i;
                    pm.F3(i, view, null);
                    yx0.H.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                if (runnable != null) {
                    runnable.run();
                }
                if (uv5Var.Q) {
                    uv5Var.v();
                    break;
                }
                break;
            case 4:
                runnable.run();
                if (uv5Var.Q) {
                    uv5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (uv5Var.Q) {
                    uv5Var.v();
                    break;
                }
                break;
        }
    }
}
