// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni2[] b;

    public /* synthetic */ si(ni2[] ni2VarArr, byte b) {
        this.a = b;
        this.b = ni2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ni2[] ni2VarArr = this.b;
        switch (b) {
            case 0:
                ni2VarArr[((Integer) view.getTag()).intValue()].c(!ni2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                ni2VarArr[((Integer) view.getTag()).intValue()].c(!ni2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                ni2VarArr[((Integer) view.getTag()).intValue()].c(!ni2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                ni2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                ni2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
