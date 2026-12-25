// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl2[] b;

    public /* synthetic */ fg(hl2[] hl2VarArr, byte b) {
        this.a = b;
        this.b = hl2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hl2[] hl2VarArr = this.b;
        switch (b) {
            case 0:
                hl2VarArr[((Integer) view.getTag()).intValue()].c(!hl2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                hl2VarArr[((Integer) view.getTag()).intValue()].c(!hl2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                hl2VarArr[((Integer) view.getTag()).intValue()].c(!hl2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                hl2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                hl2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
