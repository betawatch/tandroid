// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj2[] b;

    public /* synthetic */ df(dj2[] dj2VarArr, byte b) {
        this.a = b;
        this.b = dj2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dj2[] dj2VarArr = this.b;
        switch (b) {
            case 0:
                dj2VarArr[((Integer) view.getTag()).intValue()].c(!dj2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                dj2VarArr[((Integer) view.getTag()).intValue()].c(!dj2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                dj2VarArr[((Integer) view.getTag()).intValue()].c(!dj2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                dj2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.s7;
                dj2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
