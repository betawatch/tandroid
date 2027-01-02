// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy4 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ey4(iy4 iy4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = iy4Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        iy4 iy4Var = this.b;
        switch (b) {
            case 0:
                iy4Var.c(runnable);
                break;
            default:
                iy4Var.c(runnable);
                break;
        }
    }
}
