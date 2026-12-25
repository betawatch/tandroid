// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class hq1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d76 b;

    public /* synthetic */ hq1(d76 d76Var, wd wdVar) {
        this.a = (byte) 1;
        this.b = d76Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d76 d76Var = this.b;
        switch (b) {
            case 0:
                d76Var.s();
                break;
            case 1:
                if (d76Var.Q) {
                    d76Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                d76Var.s();
                break;
            default:
                d76Var.s();
                break;
        }
    }

    public /* synthetic */ hq1(d76 d76Var, byte b) {
        this.a = b;
        this.b = d76Var;
    }
}
