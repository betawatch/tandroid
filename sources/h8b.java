// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class h8b implements eua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y85 b;

    public /* synthetic */ h8b(y85 y85Var, byte b) {
        this.a = b;
        this.b = y85Var;
    }

    @Override // eua
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        y85 y85Var = this.b;
        switch (b) {
            case 0:
                ch9 ch9Var = (ch9) recyclerView;
                vm0.a(ch9Var, canvas, rectF, ch9Var, y85Var);
                break;
            default:
                ch9 ch9Var2 = (ch9) recyclerView;
                vm0.a(ch9Var2, canvas, rectF, ch9Var2, y85Var);
                break;
        }
    }
}
