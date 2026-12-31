// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ hj8(ij8 ij8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ij8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ij8 ij8Var = this.b;
        switch (b) {
            case 0:
                yoa yoaVar = ij8Var.d;
                if (yoaVar.L) {
                    ij8Var.L = runnable;
                    yoaVar.a(true);
                    break;
                }
                break;
            default:
                yoa yoaVar2 = ij8Var.d;
                if (yoaVar2.L) {
                    ij8Var.L = runnable;
                    yoaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
