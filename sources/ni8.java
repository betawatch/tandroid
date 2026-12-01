// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ni8(oi8 oi8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = oi8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        oi8 oi8Var = this.b;
        switch (b) {
            case 0:
                uqa uqaVar = oi8Var.d;
                if (uqaVar.I) {
                    oi8Var.I = runnable;
                    uqaVar.a(true);
                    break;
                }
                break;
            default:
                uqa uqaVar2 = oi8Var.d;
                if (uqaVar2.I) {
                    oi8Var.I = runnable;
                    uqaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
