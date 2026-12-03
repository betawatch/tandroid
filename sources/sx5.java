// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy5 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ sx5(cy5 cy5Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = cy5Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        cy5 cy5Var = this.b;
        switch (b) {
            case 0:
                runnable.run();
                if (cy5Var.O) {
                    cy5Var.v();
                    break;
                }
                break;
            case 1:
                cy5Var.v();
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    int i = -cy5Var.P;
                    cy5Var.P = i;
                    ol.B3(i, view, null);
                    vx0.E.a();
                    runnable.run();
                    break;
                }
                break;
            case 3:
                runnable.run();
                if (cy5Var.O) {
                    cy5Var.v();
                    break;
                }
                break;
            case 4:
                if (runnable != null) {
                    runnable.run();
                }
                if (cy5Var.O) {
                    cy5Var.v();
                    break;
                }
                break;
            default:
                if (runnable != null) {
                    runnable.run();
                }
                if (cy5Var.O) {
                    cy5Var.v();
                    break;
                }
                break;
        }
    }
}
