// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr6 b;

    public /* synthetic */ rr6(sr6 sr6Var, byte b) {
        this.a = b;
        this.b = sr6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sr6 sr6Var = this.b;
        switch (b) {
            case 0:
                sr6Var.d();
                gl.d3(new rr6(sr6Var, (byte) 1));
                break;
            default:
                sr6Var.X = false;
                sr6Var.Y = false;
                sr6Var.Z = null;
                ArrayList arrayList = sr6Var.a0;
                sr6Var.a0 = null;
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
