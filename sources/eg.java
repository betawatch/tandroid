// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al2[] b;

    public /* synthetic */ eg(al2[] al2VarArr, byte b) {
        this.a = b;
        this.b = al2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        al2[] al2VarArr = this.b;
        switch (b) {
            case 0:
                al2VarArr[((Integer) view.getTag()).intValue()].c(!al2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                al2VarArr[((Integer) view.getTag()).intValue()].c(!al2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                al2VarArr[((Integer) view.getTag()).intValue()].c(!al2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                al2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                al2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
