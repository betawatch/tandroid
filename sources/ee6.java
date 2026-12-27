// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee6 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;

    public /* synthetic */ ee6(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override // ege
    public final void a(Object obj) {
        e lastFragment;
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                TLRPC.User user = (TLRPC.User) obj;
                String str = LaunchActivity.I1;
                wp7.w1(launchActivity.S).N3(null, user, null, 0, null, false, false);
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str2 = LaunchActivity.I1;
                if (launchActivity.s0 != null && booleanValue && gl6.c() < 100 && (lastFragment = launchActivity.s0.getLastFragment()) != null && !(lastFragment instanceof ol6)) {
                    int b2 = gl6.b();
                    w51 b0 = w51.b0(lastFragment);
                    vj0 vj0Var = new vj0(b2 / 100.0f, lastFragment.getThemedColor(fqd.S5));
                    String M0 = oo6.M0(2131748354, null);
                    String a0 = oo6.a0("LowPowerEnabledSubtitle", null, 2131748355, String.format("%d%%", Integer.valueOf(b2)));
                    String M02 = oo6.M0(2131751358, null);
                    tc6 tc6Var = new tc6(launchActivity, (byte) 10);
                    b0.getClass();
                    Context X = b0.X();
                    bqd bqdVar = b0.c;
                    m51 m51Var = new m51(X, bqdVar);
                    m51Var.a.setImageDrawable(vj0Var);
                    m51Var.b.setText(M0);
                    m51Var.c.setText(a0);
                    n51 n51Var = new n51(bqdVar, b0.X(), true);
                    n51Var.e(M02);
                    n51Var.b = tc6Var;
                    m51Var.setButton(n51Var);
                    p51 b3 = b0.b(m51Var, 2750);
                    b3.j = 5000;
                    b3.j();
                    break;
                }
                break;
        }
    }
}
