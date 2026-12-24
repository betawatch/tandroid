// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g16 b;

    public /* synthetic */ oo1(g16 g16Var, vc vcVar) {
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
                Drawable[] drawableArr = PhotoViewer.f9;
                g16Var.s();
                break;
            default:
                g16Var.s();
                break;
        }
    }

    public /* synthetic */ oo1(g16 g16Var, byte b) {
        this.a = b;
        this.b = g16Var;
    }
}
