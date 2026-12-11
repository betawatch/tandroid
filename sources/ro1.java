// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ro1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz5 b;

    public /* synthetic */ ro1(uz5 uz5Var, uc ucVar) {
        this.a = (byte) 1;
        this.b = uz5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        uz5 uz5Var = this.b;
        switch (b) {
            case 0:
                uz5Var.s();
                break;
            case 1:
                if (uz5Var.Q) {
                    uz5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                uz5Var.s();
                break;
            default:
                uz5Var.s();
                break;
        }
    }

    public /* synthetic */ ro1(uz5 uz5Var, byte b) {
        this.a = b;
        this.b = uz5Var;
    }
}
