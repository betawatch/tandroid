// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh2[] b;

    public /* synthetic */ ie(vh2[] vh2VarArr, byte b) {
        this.a = b;
        this.b = vh2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vh2[] vh2VarArr = this.b;
        switch (b) {
            case 0:
                vh2VarArr[((Integer) view.getTag()).intValue()].c(!vh2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                vh2VarArr[((Integer) view.getTag()).intValue()].c(!vh2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                vh2VarArr[((Integer) view.getTag()).intValue()].c(!vh2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                vh2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.Z6;
                vh2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
