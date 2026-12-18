// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lp1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y56 b;

    public /* synthetic */ lp1(y56 y56Var, vc vcVar) {
        this.a = (byte) 1;
        this.b = y56Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                y56Var.s();
                break;
            case 1:
                if (y56Var.Q) {
                    y56Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                y56Var.s();
                break;
            default:
                y56Var.s();
                break;
        }
    }

    public /* synthetic */ lp1(y56 y56Var, byte b) {
        this.a = b;
        this.b = y56Var;
    }
}
