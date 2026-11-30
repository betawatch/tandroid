// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class sn1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv5 b;

    public /* synthetic */ sn1(gv5 gv5Var, jc jcVar) {
        this.a = (byte) 1;
        this.b = gv5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gv5 gv5Var = this.b;
        switch (b) {
            case 0:
                gv5Var.s();
                break;
            case 1:
                if (gv5Var.O) {
                    gv5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.d9;
                gv5Var.s();
                break;
            default:
                gv5Var.s();
                break;
        }
    }

    public /* synthetic */ sn1(gv5 gv5Var, byte b) {
        this.a = b;
        this.b = gv5Var;
    }
}
