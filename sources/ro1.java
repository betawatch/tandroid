// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy5 b;

    public /* synthetic */ ro1(cy5 cy5Var, rc rcVar) {
        this.a = (byte) 1;
        this.b = cy5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cy5 cy5Var = this.b;
        switch (b) {
            case 0:
                cy5Var.s();
                break;
            case 1:
                if (cy5Var.O) {
                    cy5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                cy5Var.s();
                break;
            default:
                cy5Var.s();
                break;
        }
    }

    public /* synthetic */ ro1(cy5 cy5Var, byte b) {
        this.a = b;
        this.b = cy5Var;
    }
}
