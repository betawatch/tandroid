// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class dp9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ep9 b;
    public final /* synthetic */ fp9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ dp9(ep9 ep9Var, fp9 fp9Var, View view) {
        this.b = ep9Var;
        this.c = fp9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        fp9 fp9Var = this.c;
        ep9 ep9Var = this.b;
        switch (b) {
            case 0:
                ep9Var.getClass();
                if (view != null) {
                    view.post(new dp9(ep9Var, fp9Var, view));
                    break;
                }
                break;
            default:
                if (fp9Var != null) {
                    ep9Var.getClass();
                    z77 z77Var = fp9Var.b;
                    if (z77Var != null) {
                        z77Var.N0 = true;
                    }
                    ArrayList arrayList = fp9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        kte kteVar = (kte) obj;
                        if (kteVar instanceof ep9) {
                            ((ep9) kteVar).x.clear();
                        }
                    }
                } else {
                    ep9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ dp9(ep9 ep9Var, View view, fp9 fp9Var) {
        this.b = ep9Var;
        this.d = view;
        this.c = fp9Var;
    }
}
