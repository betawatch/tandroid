// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class uo9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ vo9 b;
    public final /* synthetic */ wo9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ uo9(vo9 vo9Var, wo9 wo9Var, View view) {
        this.b = vo9Var;
        this.c = wo9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        wo9 wo9Var = this.c;
        vo9 vo9Var = this.b;
        switch (b) {
            case 0:
                vo9Var.getClass();
                if (view != null) {
                    view.post(new uo9(vo9Var, wo9Var, view));
                    break;
                }
                break;
            default:
                if (wo9Var != null) {
                    vo9Var.getClass();
                    a77 a77Var = wo9Var.b;
                    if (a77Var != null) {
                        a77Var.N0 = true;
                    }
                    ArrayList arrayList = wo9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        iqb iqbVar = (iqb) obj;
                        if (iqbVar instanceof vo9) {
                            ((vo9) iqbVar).x.clear();
                        }
                    }
                } else {
                    vo9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ uo9(vo9 vo9Var, View view, wo9 wo9Var) {
        this.b = vo9Var;
        this.d = view;
        this.c = wo9Var;
    }
}
