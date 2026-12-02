// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr6 b;

    public /* synthetic */ qr6(rr6 rr6Var, byte b) {
        this.a = b;
        this.b = rr6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rr6 rr6Var = this.b;
        switch (b) {
            case 0:
                rr6Var.d();
                gl.d3(new qr6(rr6Var, (byte) 1));
                break;
            default:
                rr6Var.X = false;
                rr6Var.Y = false;
                rr6Var.Z = null;
                ArrayList arrayList = rr6Var.a0;
                rr6Var.a0 = null;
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
