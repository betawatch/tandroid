// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ sm8(tm8 tm8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = tm8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        tm8 tm8Var = this.b;
        switch (b) {
            case 0:
                kva kvaVar = tm8Var.d;
                if (kvaVar.I) {
                    tm8Var.I = runnable;
                    kvaVar.a(true);
                    break;
                }
                break;
            default:
                kva kvaVar2 = tm8Var.d;
                if (kvaVar2.I) {
                    tm8Var.I = runnable;
                    kvaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
