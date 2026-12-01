// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class eo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx5 b;

    public /* synthetic */ eo1(hx5 hx5Var, jc jcVar) {
        this.a = (byte) 1;
        this.b = hx5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hx5 hx5Var = this.b;
        switch (b) {
            case 0:
                hx5Var.s();
                break;
            case 1:
                if (hx5Var.O) {
                    hx5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                hx5Var.s();
                break;
            default:
                hx5Var.s();
                break;
        }
    }

    public /* synthetic */ eo1(hx5 hx5Var, byte b) {
        this.a = b;
        this.b = hx5Var;
    }
}
