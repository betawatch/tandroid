// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ng8(og8 og8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = og8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        og8 og8Var = this.b;
        switch (b) {
            case 0:
                bka bkaVar = og8Var.d;
                if (bkaVar.L) {
                    og8Var.L = runnable;
                    bkaVar.a(true);
                    break;
                }
                break;
            default:
                bka bkaVar2 = og8Var.d;
                if (bkaVar2.L) {
                    og8Var.L = runnable;
                    bkaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
