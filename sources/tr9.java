// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class tr9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ur9 b;
    public final /* synthetic */ vr9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ tr9(ur9 ur9Var, vr9 vr9Var, View view) {
        this.b = ur9Var;
        this.c = vr9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        vr9 vr9Var = this.c;
        ur9 ur9Var = this.b;
        switch (b) {
            case 0:
                ur9Var.getClass();
                if (view != null) {
                    view.post(new tr9(ur9Var, vr9Var, view));
                    break;
                }
                break;
            default:
                if (vr9Var != null) {
                    ur9Var.getClass();
                    e97 e97Var = vr9Var.b;
                    if (e97Var != null) {
                        e97Var.N0 = true;
                    }
                    ArrayList arrayList = vr9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        wtb wtbVar = (wtb) obj;
                        if (wtbVar instanceof ur9) {
                            ((ur9) wtbVar).x.clear();
                        }
                    }
                } else {
                    ur9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ tr9(ur9 ur9Var, View view, vr9 vr9Var) {
        this.b = ur9Var;
        this.d = view;
        this.c = vr9Var;
    }
}
