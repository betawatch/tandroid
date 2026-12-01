// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ mi8(ni8 ni8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ni8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ni8 ni8Var = this.b;
        switch (b) {
            case 0:
                tqa tqaVar = ni8Var.d;
                if (tqaVar.I) {
                    ni8Var.I = runnable;
                    tqaVar.a(true);
                    break;
                }
                break;
            default:
                tqa tqaVar2 = ni8Var.d;
                if (tqaVar2.I) {
                    ni8Var.I = runnable;
                    tqaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
