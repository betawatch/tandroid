// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class si implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi2[] b;

    public /* synthetic */ si(oi2[] oi2VarArr, byte b) {
        this.a = b;
        this.b = oi2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        oi2[] oi2VarArr = this.b;
        switch (b) {
            case 0:
                oi2VarArr[((Integer) view.getTag()).intValue()].c(!oi2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                oi2VarArr[((Integer) view.getTag()).intValue()].c(!oi2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                oi2VarArr[((Integer) view.getTag()).intValue()].c(!oi2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                oi2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                oi2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
