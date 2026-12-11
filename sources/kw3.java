// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw3 b;

    public /* synthetic */ kw3(mw3 mw3Var, byte b) {
        this.a = b;
        this.b = mw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        mw3 mw3Var = this.b;
        switch (b) {
            case 0:
                mw3Var.post(new kw3(mw3Var, b2));
                break;
            case 1:
                mw3Var.h();
                mw3Var.d();
                break;
            case 2:
                mw3Var.y = false;
                mw3Var.d = false;
                mw3Var.h();
                ArrayList arrayList = mw3Var.a;
                if (!arrayList.isEmpty()) {
                    ((qxa) arrayList.get(0)).q = new kw3(mw3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(mw3Var.getHeight(), 2.0d) + Math.pow(mw3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((qxa) obj).j(mw3Var.w, mw3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                mw3Var.post(new kw3(mw3Var, (byte) 4));
                break;
            default:
                mw3Var.j(false, true);
                break;
        }
    }
}
