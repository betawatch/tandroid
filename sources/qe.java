// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
