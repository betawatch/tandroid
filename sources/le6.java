// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le6 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;

    public /* synthetic */ le6(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override // kyc
    public final void a(Object obj) {
        e lastFragment;
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                TLRPC.User user = (TLRPC.User) obj;
                String str = LaunchActivity.J1;
                pq7.v1(launchActivity.S).L3(null, user, null, 0, null, false, false);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.J1;
                if (launchActivity.s0 != null && booleanValue && ol6.c() < 100 && (lastFragment = launchActivity.s0.getLastFragment()) != null && !(lastFragment instanceof wl6)) {
                    int b2 = ol6.b();
                    d61 b0 = d61.b0(lastFragment);
                    yj0 yj0Var = new yj0(b2 / 100.0f, lastFragment.getThemedColor(l8c.S5));
                    String M0 = xo6.M0(2131748351, null);
                    String a0 = xo6.a0("LowPowerEnabledSubtitle", null, 2131748352, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = xo6.M0(2131751358, null);
                    zc6 zc6Var = new zc6(launchActivity, (byte) 11);
                    b0.getClass();
                    Context X = b0.X();
                    h8c h8cVar = b0.c;
                    t51 t51Var = new t51(X, h8cVar);
                    t51Var.a.setImageDrawable(yj0Var);
                    t51Var.b.setText(M0);
                    t51Var.c.setText(a0);
                    u51 u51Var = new u51(h8cVar, b0.X(), true);
                    u51Var.e(M02);
                    u51Var.b = zc6Var;
                    t51Var.setButton(u51Var);
                    w51 b3 = b0.b(t51Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    break;
                }
                break;
        }
    }
}
