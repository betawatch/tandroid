// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class f28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h28 b;

    public /* synthetic */ f28(h28 h28Var, byte b) {
        this.a = b;
        this.b = h28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h28 h28Var = this.b;
        switch (b) {
            case 0:
                h28Var.invalidate();
                h28Var.b();
                break;
            default:
                ArrayList arrayList = h28Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((z99) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
