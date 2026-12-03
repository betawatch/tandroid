// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii2[] b;

    public /* synthetic */ qe(ii2[] ii2VarArr, byte b) {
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
                RectF rectF = ProfileActivity.Z6;
                ii2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
