// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz4 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ fz4(jz4 jz4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = jz4Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        jz4 jz4Var = this.b;
        switch (b) {
            case 0:
                jz4Var.c(runnable);
                break;
            default:
                jz4Var.c(runnable);
                break;
        }
    }
}
