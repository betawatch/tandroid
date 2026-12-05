// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii2[] b;

    public /* synthetic */ re(ii2[] ii2VarArr, byte b) {
        this.a = b;
        this.b = ii2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ii2[] ii2VarArr = this.b;
        switch (b) {
            case 0:
                ii2VarArr[((Integer) view.getTag()).intValue()].c(!ii2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                ii2VarArr[((Integer) view.getTag()).intValue()].c(!ii2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                ii2VarArr[((Integer) view.getTag()).intValue()].c(!ii2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                ii2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.a7;
                ii2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
