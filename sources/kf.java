// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ai2[] b;

    public /* synthetic */ kf(ai2[] ai2VarArr, byte b) {
        this.a = b;
        this.b = ai2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ai2[] ai2VarArr = this.b;
        switch (b) {
            case 0:
                ai2VarArr[((Integer) view.getTag()).intValue()].c(!ai2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                ai2VarArr[((Integer) view.getTag()).intValue()].c(!ai2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                ai2VarArr[((Integer) view.getTag()).intValue()].c(!ai2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                ai2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.e7;
                ai2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
