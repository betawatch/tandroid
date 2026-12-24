// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class jq1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g76 b;

    public /* synthetic */ jq1(g76 g76Var, wd wdVar) {
        this.a = (byte) 1;
        this.b = g76Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                g76Var.s();
                break;
            case 1:
                if (g76Var.Q) {
                    g76Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                g76Var.s();
                break;
            default:
                g76Var.s();
                break;
        }
    }

    public /* synthetic */ jq1(g76 g76Var, byte b) {
        this.a = b;
        this.b = g76Var;
    }
}
