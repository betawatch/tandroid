// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by5 b;

    public /* synthetic */ ro1(by5 by5Var, rc rcVar) {
        this.a = (byte) 1;
        this.b = by5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        by5 by5Var = this.b;
        switch (b) {
            case 0:
                by5Var.s();
                break;
            case 1:
                if (by5Var.O) {
                    by5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                by5Var.s();
                break;
            default:
                by5Var.s();
                break;
        }
    }

    public /* synthetic */ ro1(by5 by5Var, byte b) {
        this.a = b;
        this.b = by5Var;
    }
}
