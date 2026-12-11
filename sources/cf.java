// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri2[] b;

    public /* synthetic */ cf(ri2[] ri2VarArr, byte b) {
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
