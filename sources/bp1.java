// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ bp1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pr1 pr1Var;
        ec2 ec2Var;
        y57 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.V4();
                break;
            case 1:
                if (!e.hasSheets(cv1Var) && (pr1Var = cv1Var.a0) != null) {
                    pr1Var.setFieldFocused(true);
                    cv1Var.a0.o1();
                    break;
                }
                break;
            case 2:
                cv1Var.Cd();
                cv1Var.N7();
                gl.e0(cv1Var.A0, new il1(cv1Var, (byte) 4));
                cv1Var.F5();
                gr1 gr1Var = cv1Var.m3;
                if (gr1Var != null) {
                    gr1Var.setTranslationX(cv1Var.n7() / 2.0f);
                }
                fr1 fr1Var = cv1Var.n3;
                if (fr1Var != null) {
                    fr1Var.setTranslationX(cv1Var.n7() / 2.0f);
                }
                FrameLayout frameLayout = cv1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(cv1Var.n7() / 2.0f);
                }
                cv1Var.d5();
                cv1Var.E5();
                break;
            case 3:
                n0c d0 = n0c.d0(-cv1Var.l6, 0L);
                d0.E = cv1Var;
                cv1Var.presentFragment(d0);
                break;
            case 4:
                cv1Var.Gc(true);
                break;
            case 5:
                int i = cv1.Bd;
                cv1Var.k5();
                break;
            case 6:
                int i2 = cv1.Bd;
                if (cv1Var.O1 == null) {
                    ec2 ec2Var2 = null;
                    for (int childCount = cv1Var.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = cv1Var.A0.getChildAt(childCount);
                        if ((childAt instanceof ec2) && (primaryMessageObject = (ec2Var = (ec2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            ec2Var2 = ec2Var;
                        }
                    }
                    cv1Var.Ub(ec2Var2);
                    break;
                }
                break;
            case 7:
                int i3 = cv1.Bd;
                cv1Var.gb();
                break;
            default:
                if (cv1Var.getParentLayout() != null) {
                    k2c.L0(cv1Var);
                    break;
                }
                break;
        }
    }
}
