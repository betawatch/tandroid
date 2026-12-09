// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri2[] b;

    public /* synthetic */ df(ri2[] ri2VarArr, byte b) {
        this.a = b;
        this.b = ri2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ri2[] ri2VarArr = this.b;
        switch (b) {
            case 0:
                ri2VarArr[((Integer) view.getTag()).intValue()].c(!ri2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                ri2VarArr[((Integer) view.getTag()).intValue()].c(!ri2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                ri2VarArr[((Integer) view.getTag()).intValue()].c(!ri2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                ri2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.s7;
                ri2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
