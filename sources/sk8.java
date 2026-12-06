// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ sk8(tk8 tk8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = tk8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        tk8 tk8Var = this.b;
        switch (b) {
            case 0:
                jta jtaVar = tk8Var.d;
                if (jtaVar.I) {
                    tk8Var.I = runnable;
                    jtaVar.a(true);
                    break;
                }
                break;
            default:
                jta jtaVar2 = tk8Var.d;
                if (jtaVar2.I) {
                    tk8Var.I = runnable;
                    jtaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
