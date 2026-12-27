// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class shb implements j3b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad5 b;

    public /* synthetic */ shb(ad5 ad5Var, byte b) {
        this.a = b;
        this.b = ad5Var;
    }

    @Override // j3b
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        ad5 ad5Var = this.b;
        switch (b) {
            case 0:
                oo9 oo9Var = (oo9) recyclerView;
                rn0.a(oo9Var, canvas, rectF, oo9Var, ad5Var);
                break;
            default:
                oo9 oo9Var2 = (oo9) recyclerView;
                rn0.a(oo9Var2, canvas, rectF, oo9Var2, ad5Var);
                break;
        }
    }
}
