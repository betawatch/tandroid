// default package

import android.graphics.Paint;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lc5 extends Paint {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lc5(Object obj, byte b) {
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
                ViewGroup viewGroup = ((rd5) obj).b;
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
                ms9 ms9Var = (ms9) obj;
                ms9Var.a.setAlpha(Math.round(i * 0.2f));
                ms9Var.invalidate();
                break;
        }
    }

    public lc5(rd5 rd5Var) {
        this.a = (byte) 0;
        this.b = rd5Var;
    }
}
