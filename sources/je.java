// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch2[] b;

    public /* synthetic */ je(ch2[] ch2VarArr, byte b) {
        this.a = b;
        this.b = ch2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ch2[] ch2VarArr = this.b;
        switch (b) {
            case 0:
                ch2VarArr[((Integer) view.getTag()).intValue()].c(!ch2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                ch2VarArr[((Integer) view.getTag()).intValue()].c(!ch2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                ch2VarArr[((Integer) view.getTag()).intValue()].c(!ch2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                ch2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.Z6;
                ch2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
