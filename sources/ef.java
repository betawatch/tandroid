// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk2[] b;

    public /* synthetic */ ef(gk2[] gk2VarArr, byte b) {
        this.a = b;
        this.b = gk2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gk2[] gk2VarArr = this.b;
        switch (b) {
            case 0:
                gk2VarArr[((Integer) view.getTag()).intValue()].c(!gk2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                gk2VarArr[((Integer) view.getTag()).intValue()].c(!gk2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                gk2VarArr[((Integer) view.getTag()).intValue()].c(!gk2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                gk2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.v7;
                gk2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
