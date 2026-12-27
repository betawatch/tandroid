// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class cq1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w66 b;

    public /* synthetic */ cq1(w66 w66Var, wd wdVar) {
        this.a = (byte) 1;
        this.b = w66Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        w66 w66Var = this.b;
        switch (b) {
            case 0:
                w66Var.s();
                break;
            case 1:
                if (w66Var.Q) {
                    w66Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                w66Var.s();
                break;
            default:
                w66Var.s();
                break;
        }
    }

    public /* synthetic */ cq1(w66 w66Var, byte b) {
        this.a = b;
        this.b = w66Var;
    }
}
