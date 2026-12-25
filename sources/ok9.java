// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok9 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl9 b;

    public /* synthetic */ ok9(bl9 bl9Var, byte b) {
        this.a = b;
        this.b = bl9Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        bl9 bl9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = bl9Var.d;
                bl9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof zk9)) {
                    ((zk9) view).f(((sk9) arrayList.get(U)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof zk9) {
                    zk9 zk9Var = (zk9) view;
                    yk9 yk9Var = zk9Var.b;
                    zk9Var.R = false;
                    yk9Var.setAlpha(1.0f);
                    if (!bl9Var.R0) {
                        zk9Var.c();
                        break;
                    } else {
                        yk9Var.setScaleX(zk9Var.M * (zk9Var.x ? 0.76f : 1.0f));
                        yk9Var.setScaleY(zk9Var.M * (zk9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
