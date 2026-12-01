// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix5 b;

    public /* synthetic */ eo1(ix5 ix5Var, jc jcVar) {
        this.a = (byte) 1;
        this.b = ix5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ix5 ix5Var = this.b;
        switch (b) {
            case 0:
                ix5Var.s();
                break;
            case 1:
                if (ix5Var.O) {
                    ix5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                ix5Var.s();
                break;
            default:
                ix5Var.s();
                break;
        }
    }

    public /* synthetic */ eo1(ix5 ix5Var, byte b) {
        this.a = b;
        this.b = ix5Var;
    }
}
