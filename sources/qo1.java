// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t06 b;

    public /* synthetic */ qo1(t06 t06Var, vc vcVar) {
        this.a = (byte) 1;
        this.b = t06Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                t06Var.s();
                break;
            case 1:
                if (t06Var.Q) {
                    t06Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                t06Var.s();
                break;
            default:
                t06Var.s();
                break;
        }
    }

    public /* synthetic */ qo1(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }
}
