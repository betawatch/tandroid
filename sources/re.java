// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji2[] b;

    public /* synthetic */ re(ji2[] ji2VarArr, byte b) {
        this.a = b;
        this.b = ji2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ji2[] ji2VarArr = this.b;
        switch (b) {
            case 0:
                ji2VarArr[((Integer) view.getTag()).intValue()].c(!ji2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                ji2VarArr[((Integer) view.getTag()).intValue()].c(!ji2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                ji2VarArr[((Integer) view.getTag()).intValue()].c(!ji2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                ji2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.a7;
                ji2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
