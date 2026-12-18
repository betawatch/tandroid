// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ lt8(mt8 mt8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = mt8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        mt8 mt8Var = this.b;
        switch (b) {
            case 0:
                i3b i3bVar = mt8Var.d;
                if (i3bVar.L) {
                    mt8Var.L = runnable;
                    i3bVar.a(true);
                    break;
                }
                break;
            default:
                i3b i3bVar2 = mt8Var.d;
                if (i3bVar2.L) {
                    mt8Var.L = runnable;
                    i3bVar2.a(true);
                    break;
                }
                break;
        }
    }
}
