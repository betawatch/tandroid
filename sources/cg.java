// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg2[] b;

    public /* synthetic */ cg(gg2[] gg2VarArr, byte b) {
        this.a = b;
        this.b = gg2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gg2[] gg2VarArr = this.b;
        switch (b) {
            case 0:
                gg2VarArr[((Integer) view.getTag()).intValue()].c(!gg2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                gg2VarArr[((Integer) view.getTag()).intValue()].c(!gg2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                gg2VarArr[((Integer) view.getTag()).intValue()].c(!gg2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                gg2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                gg2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
