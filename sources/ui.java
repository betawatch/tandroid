// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bh2[] b;

    public /* synthetic */ ui(bh2[] bh2VarArr, byte b) {
        this.a = b;
        this.b = bh2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bh2[] bh2VarArr = this.b;
        switch (b) {
            case 0:
                bh2VarArr[((Integer) view.getTag()).intValue()].c(!bh2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                bh2VarArr[((Integer) view.getTag()).intValue()].c(!bh2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                bh2VarArr[((Integer) view.getTag()).intValue()].c(!bh2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                bh2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                bh2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
