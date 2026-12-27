// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk2[] b;

    public /* synthetic */ eg(zk2[] zk2VarArr, byte b) {
        this.a = b;
        this.b = zk2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zk2[] zk2VarArr = this.b;
        switch (b) {
            case 0:
                zk2VarArr[((Integer) view.getTag()).intValue()].c(!zk2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                zk2VarArr[((Integer) view.getTag()).intValue()].c(!zk2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                zk2VarArr[((Integer) view.getTag()).intValue()].c(!zk2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                zk2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                zk2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
