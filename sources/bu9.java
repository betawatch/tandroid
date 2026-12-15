// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bu9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ cu9 b;
    public final /* synthetic */ du9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ bu9(cu9 cu9Var, du9 du9Var, View view) {
        this.b = cu9Var;
        this.c = du9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        du9 du9Var = this.c;
        cu9 cu9Var = this.b;
        switch (b) {
            case 0:
                cu9Var.getClass();
                if (view != null) {
                    view.post(new bu9(cu9Var, du9Var, view));
                    break;
                }
                break;
            default:
                if (du9Var != null) {
                    cu9Var.getClass();
                    bb7 bb7Var = du9Var.b;
                    if (bb7Var != null) {
                        bb7Var.N0 = true;
                    }
                    ArrayList arrayList = du9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        rwb rwbVar = (rwb) obj;
                        if (rwbVar instanceof cu9) {
                            ((cu9) rwbVar).x.clear();
                        }
                    }
                } else {
                    cu9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ bu9(cu9 cu9Var, View view, du9 du9Var) {
        this.b = cu9Var;
        this.d = view;
        this.c = du9Var;
    }
}
