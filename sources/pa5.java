// default package

import android.graphics.Paint;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pa5 extends Paint {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pa5(Object obj, byte b) {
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
                ViewGroup viewGroup = ((vb5) obj).b;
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
                do9 do9Var = (do9) obj;
                do9Var.a.setAlpha(Math.round(i * 0.2f));
                do9Var.invalidate();
                break;
        }
    }

    public pa5(vb5 vb5Var) {
        this.a = (byte) 0;
        this.b = vb5Var;
    }
}
