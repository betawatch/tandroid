// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw1 b;
    public final /* synthetic */ ug7 c;

    public /* synthetic */ tv1(jw1 jw1Var, ug7 ug7Var, byte b) {
        this.a = b;
        this.b = jw1Var;
        this.c = ug7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ug7 ug7Var = this.c;
        jw1 jw1Var = this.b;
        switch (b) {
            case 0:
                zw1 zw1Var = jw1Var.a;
                zw1Var.o6();
                UndoView undoView = zw1Var.Q3;
                if (undoView != null) {
                    undoView.k(0L, (zw1Var.d0.getVisibility() != 0 || zw1Var.W.getVisibility() == 0) ? 17 : 16, ug7Var.C0(), null, null, new tv1(jw1Var, ug7Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                zw1 zw1Var2 = jw1Var.a;
                zw1Var2.Bc = ug7Var.f1();
                zw1Var2.Cc = 0;
                break;
            default:
                zw1 zw1Var3 = jw1Var.a;
                if (zw1Var3.x5()) {
                    loa b2 = loa.b(ug7Var.C0(), zw1Var3.o6, zw1Var3.I5, zw1Var3.p4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = zw1Var3.d7();
                    zw1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
