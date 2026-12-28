// default package

import android.graphics.Paint;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ef5 extends Paint {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ef5(Object obj, byte b) {
        super(1);
        this.a = b;
        this.b = obj;
    }

    @Override // android.graphics.Paint
    public final void setAlpha(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.setAlpha(i);
                ViewGroup viewGroup = ((mg5) obj).b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 1:
                super.setAlpha(i);
                ((ProfileActivity) obj).fragmentView.invalidate();
                break;
            default:
                super.setAlpha(i);
                rw9 rw9Var = (rw9) obj;
                rw9Var.a.setAlpha(Math.round(i * 0.2f));
                rw9Var.invalidate();
                break;
        }
    }

    public ef5(mg5 mg5Var) {
        this.a = (byte) 0;
        this.b = mg5Var;
    }
}
