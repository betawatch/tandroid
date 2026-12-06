// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ qm1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                ns1 ns1Var = gw1Var.m2;
                if (ns1Var != null) {
                    ns1Var.c(false);
                    break;
                }
                break;
            case 1:
                gw1Var.D9();
                break;
            case 2:
                gw1Var.y6(false, true, 0.0f);
                break;
            case 3:
                gw1Var.y6(false, true, 0.0f);
                break;
            case 4:
                gw1Var.y6(false, true, 0.0f);
                break;
            case 5:
                gw1Var.y6(false, true, 0.0f);
                break;
            case 6:
                gw1Var.y6(false, true, 0.0f);
                break;
            case 7:
                gw1Var.Ec = null;
                break;
            default:
                gw1Var.y6(false, true, 0.0f);
                break;
        }
    }
}
