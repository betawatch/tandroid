// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j86 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;

    public /* synthetic */ j86(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override // cqc
    public final void a(Object obj) {
        e lastFragment;
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                TLRPC.User user = (TLRPC.User) obj;
                String str = LaunchActivity.G1;
                pk7.u1(launchActivity.P).J3(null, user, null, 0, null, false, false);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.G1;
                if (launchActivity.p0 != null && booleanValue && nf6.c() < 100 && (lastFragment = launchActivity.p0.getLastFragment()) != null && !(lastFragment instanceof vf6)) {
                    int b2 = nf6.b();
                    j41 b0 = j41.b0(lastFragment);
                    mi0 mi0Var = new mi0(b2 / 100.0f, lastFragment.getThemedColor(p0c.S5));
                    String M0 = wi6.M0(2131748384, null);
                    String a0 = wi6.a0("LowPowerEnabledSubtitle", null, 2131748385, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = wi6.M0(2131751391, null);
                    x66 x66Var = new x66(launchActivity, (byte) 11);
                    b0.getClass();
                    Context X = b0.X();
                    k0c k0cVar = b0.c;
                    y31 y31Var = new y31(X, k0cVar);
                    y31Var.a.setImageDrawable(mi0Var);
                    y31Var.b.setText(M0);
                    y31Var.c.setText(a0);
                    z31 z31Var = new z31(k0cVar, b0.X(), true);
                    z31Var.e(M02);
                    z31Var.b = x66Var;
                    y31Var.setButton(z31Var);
                    b41 b3 = b0.b(y31Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    break;
                }
                break;
        }
    }
}
