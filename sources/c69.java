// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c69 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q69 b;

    public /* synthetic */ c69(q69 q69Var, byte b) {
        this.a = b;
        this.b = q69Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        q69 q69Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = q69Var.d;
                q69Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof o69)) {
                    ((o69) view).f(((g69) arrayList.get(S)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof o69) {
                    o69 o69Var = (o69) view;
                    n69 n69Var = o69Var.b;
                    o69Var.O = false;
                    n69Var.setAlpha(1.0f);
                    if (!q69Var.O0) {
                        o69Var.c();
                        break;
                    } else {
                        n69Var.setScaleX(o69Var.J * (o69Var.x ? 0.76f : 1.0f));
                        n69Var.setScaleY(o69Var.J * (o69Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
