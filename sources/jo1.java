// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class jo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny5 b;

    public /* synthetic */ jo1(ny5 ny5Var, sc scVar) {
        this.a = (byte) 1;
        this.b = ny5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ny5 ny5Var = this.b;
        switch (b) {
            case 0:
                ny5Var.s();
                break;
            case 1:
                if (ny5Var.P) {
                    ny5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                ny5Var.s();
                break;
            default:
                ny5Var.s();
                break;
        }
    }

    public /* synthetic */ jo1(ny5 ny5Var, byte b) {
        this.a = b;
        this.b = ny5Var;
    }
}
