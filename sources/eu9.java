// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class eu9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ fu9 b;
    public final /* synthetic */ gu9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ eu9(fu9 fu9Var, gu9 gu9Var, View view) {
        this.b = fu9Var;
        this.c = gu9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        gu9 gu9Var = this.c;
        fu9 fu9Var = this.b;
        switch (b) {
            case 0:
                fu9Var.getClass();
                if (view != null) {
                    view.post(new eu9(fu9Var, gu9Var, view));
                    break;
                }
                break;
            default:
                if (gu9Var != null) {
                    fu9Var.getClass();
                    db7 db7Var = gu9Var.b;
                    if (db7Var != null) {
                        db7Var.N0 = true;
                    }
                    ArrayList arrayList = gu9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        twb twbVar = (twb) obj;
                        if (twbVar instanceof fu9) {
                            ((fu9) twbVar).x.clear();
                        }
                    }
                } else {
                    fu9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ eu9(fu9 fu9Var, View view, gu9 gu9Var) {
        this.b = fu9Var;
        this.d = view;
        this.c = gu9Var;
    }
}
