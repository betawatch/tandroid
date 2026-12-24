// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol9 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm9 b;

    public /* synthetic */ ol9(bm9 bm9Var, byte b) {
        this.a = b;
        this.b = bm9Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        bm9 bm9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = bm9Var.d;
                bm9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof zl9)) {
                    ((zl9) view).f(((sl9) arrayList.get(U)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof zl9) {
                    zl9 zl9Var = (zl9) view;
                    yl9 yl9Var = zl9Var.b;
                    zl9Var.R = false;
                    yl9Var.setAlpha(1.0f);
                    if (!bm9Var.R0) {
                        zl9Var.c();
                        break;
                    } else {
                        yl9Var.setScaleX(zl9Var.M * (zl9Var.x ? 0.76f : 1.0f));
                        yl9Var.setScaleY(zl9Var.M * (zl9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
