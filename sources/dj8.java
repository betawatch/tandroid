// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ dj8(ej8 ej8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ej8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ej8 ej8Var = this.b;
        switch (b) {
            case 0:
                kra kraVar = ej8Var.d;
                if (kraVar.I) {
                    ej8Var.I = runnable;
                    kraVar.a(true);
                    break;
                }
                break;
            default:
                kra kraVar2 = ej8Var.d;
                if (kraVar2.I) {
                    ej8Var.I = runnable;
                    kraVar2.a(true);
                    break;
                }
                break;
        }
    }
}
