// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class og9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ og9(ny0 ny0Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ny0Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                ny0Var.dismiss();
                runnable.run();
                break;
            case 1:
                ny0Var.dismiss();
                runnable.run();
                break;
            default:
                ny0Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
