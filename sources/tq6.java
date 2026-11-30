// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uq6 b;

    public /* synthetic */ tq6(uq6 uq6Var, byte b) {
        this.a = b;
        this.b = uq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uq6 uq6Var = this.b;
        switch (b) {
            case 0:
                uq6Var.d();
                hl.d3(new tq6(uq6Var, (byte) 1));
                break;
            default:
                uq6Var.X = false;
                uq6Var.Y = false;
                uq6Var.Z = null;
                ArrayList arrayList = uq6Var.a0;
                uq6Var.a0 = null;
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((Runnable) arrayList.get(i)).run();
                    }
                    break;
                }
                break;
        }
    }
}
