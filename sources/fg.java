// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl2[] b;

    public /* synthetic */ fg(jl2[] jl2VarArr, byte b) {
        this.a = b;
        this.b = jl2VarArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jl2[] jl2VarArr = this.b;
        switch (b) {
            case 0:
                jl2VarArr[((Integer) view.getTag()).intValue()].c(!jl2VarArr[r4.intValue()].b(), true);
                break;
            case 1:
                jl2VarArr[((Integer) view.getTag()).intValue()].c(!jl2VarArr[r4.intValue()].b(), true);
                break;
            case 2:
                jl2VarArr[((Integer) view.getTag()).intValue()].c(!jl2VarArr[r4.intValue()].b(), true);
                break;
            case 3:
                jl2VarArr[0].c(!r3.b(), true);
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                jl2VarArr[0].c(!r3.b(), true);
                break;
        }
    }
}
