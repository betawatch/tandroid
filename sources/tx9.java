// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tx9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i01 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ tx9(i01 i01Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = i01Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        i01 i01Var = this.b;
        switch (b) {
            case 0:
                i01Var.dismiss();
                runnable.run();
                break;
            case 1:
                i01Var.dismiss();
                runnable.run();
                break;
            default:
                i01Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
