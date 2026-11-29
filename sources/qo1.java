// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class qo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw5 b;

    public /* synthetic */ qo1(bw5 bw5Var, kd kdVar) {
        this.a = (byte) 1;
        this.b = bw5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bw5 bw5Var = this.b;
        switch (b) {
            case 0:
                bw5Var.r();
                break;
            case 1:
                if (bw5Var.J) {
                    bw5Var.u();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                bw5Var.r();
                break;
            default:
                bw5Var.r();
                break;
        }
    }

    public /* synthetic */ qo1(bw5 bw5Var, byte b) {
        this.a = b;
        this.b = bw5Var;
    }
}
