// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class so1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g16 b;

    public /* synthetic */ so1(g16 g16Var, sd sdVar) {
        this.a = (byte) 1;
        this.b = g16Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g16 g16Var = this.b;
        switch (b) {
            case 0:
                g16Var.s();
                break;
            case 1:
                if (g16Var.Q) {
                    g16Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                g16Var.s();
                break;
            default:
                g16Var.s();
                break;
        }
    }

    public /* synthetic */ so1(g16 g16Var, byte b) {
        this.a = b;
        this.b = g16Var;
    }
}
