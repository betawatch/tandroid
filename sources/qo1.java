// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s06 b;

    public /* synthetic */ qo1(s06 s06Var, vc vcVar) {
        this.a = (byte) 1;
        this.b = s06Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        s06 s06Var = this.b;
        switch (b) {
            case 0:
                s06Var.s();
                break;
            case 1:
                if (s06Var.Q) {
                    s06Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                s06Var.s();
                break;
            default:
                s06Var.s();
                break;
        }
    }

    public /* synthetic */ qo1(s06 s06Var, byte b) {
        this.a = b;
        this.b = s06Var;
    }
}
