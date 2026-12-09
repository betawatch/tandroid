// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class uo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz5 b;

    public /* synthetic */ uo1(wz5 wz5Var, vc vcVar) {
        this.a = (byte) 1;
        this.b = wz5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                wz5Var.s();
                break;
            case 1:
                if (wz5Var.Q) {
                    wz5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                wz5Var.s();
                break;
            default:
                wz5Var.s();
                break;
        }
    }

    public /* synthetic */ uo1(wz5 wz5Var, byte b) {
        this.a = b;
        this.b = wz5Var;
    }
}
