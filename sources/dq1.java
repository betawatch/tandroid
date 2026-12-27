// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class dq1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y66 b;

    public /* synthetic */ dq1(y66 y66Var, wd wdVar) {
        this.a = (byte) 1;
        this.b = y66Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        y66 y66Var = this.b;
        switch (b) {
            case 0:
                y66Var.s();
                break;
            case 1:
                if (y66Var.Q) {
                    y66Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                y66Var.s();
                break;
            default:
                y66Var.s();
                break;
        }
    }

    public /* synthetic */ dq1(y66 y66Var, byte b) {
        this.a = b;
        this.b = y66Var;
    }
}
