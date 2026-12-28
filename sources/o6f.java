// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o6f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6f b;

    public /* synthetic */ o6f(u6f u6fVar, byte b) {
        this.a = b;
        this.b = u6fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u6f u6fVar = this.b;
        switch (b) {
            case 0:
                u6fVar.Y0(true);
                break;
            case 1:
                u6fVar.X1.setVisibility(8);
                break;
            case 2:
                u6fVar.U0();
                u6fVar.c1(true, false);
                break;
            case 3:
                zo7 zo7Var = u6fVar.T1;
                zo7Var.b.s(ki6.M0(2131745398, null), true);
                break;
            case 4:
                zo7 zo7Var2 = u6fVar.T1;
                zo7Var2.b.s(ki6.M0(2131749339, null), true);
                break;
            case 5:
                u6fVar.U0();
                u6fVar.c1(true, false);
                break;
            case 6:
                u6fVar.X1.setVisibility(8);
                break;
            case 7:
                ArrayList arrayList = u6fVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(sy6.e0(u6fVar.a).m1);
                    u6fVar.b1(true, true);
                    break;
                }
                break;
            case 8:
                u6fVar.U0();
                u6fVar.c1(true, false);
                break;
            case 9:
                u6fVar.b1(true, true);
                break;
            case 10:
                u6fVar.dismiss();
                break;
            default:
                u6fVar.U0();
                u6fVar.c1(true, false);
                break;
        }
    }
}
