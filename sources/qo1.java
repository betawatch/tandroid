// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class qo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v06 b;

    public /* synthetic */ qo1(v06 v06Var, vc vcVar) {
        this.a = (byte) 1;
        this.b = v06Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        v06 v06Var = this.b;
        switch (b) {
            case 0:
                v06Var.s();
                break;
            case 1:
                if (v06Var.Q) {
                    v06Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                v06Var.s();
                break;
            default:
                v06Var.s();
                break;
        }
    }

    public /* synthetic */ qo1(v06 v06Var, byte b) {
        this.a = b;
        this.b = v06Var;
    }
}
