// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class qo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q06 b;

    public /* synthetic */ qo1(q06 q06Var, vc vcVar) {
        this.a = (byte) 1;
        this.b = q06Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        q06 q06Var = this.b;
        switch (b) {
            case 0:
                q06Var.s();
                break;
            case 1:
                if (q06Var.Q) {
                    q06Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                q06Var.s();
                break;
            default:
                q06Var.s();
                break;
        }
    }

    public /* synthetic */ qo1(q06 q06Var, byte b) {
        this.a = b;
        this.b = q06Var;
    }
}
