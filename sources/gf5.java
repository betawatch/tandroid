// default package

import android.graphics.Paint;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gf5 extends Paint {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gf5(Object obj, byte b) {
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
                ViewGroup viewGroup = ((og5) obj).b;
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
                ly9 ly9Var = (ly9) obj;
                ly9Var.a.setAlpha(Math.round(i * 0.2f));
                ly9Var.invalidate();
                break;
        }
    }

    public gf5(og5 og5Var) {
        this.a = (byte) 0;
        this.b = og5Var;
    }
}
