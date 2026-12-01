// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ np1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        as1 as1Var;
        yc2 yc2Var;
        a87 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.V4();
                break;
            case 1:
                if (!e.hasSheets(ov1Var) && (as1Var = ov1Var.a0) != null) {
                    as1Var.setFieldFocused(true);
                    ov1Var.a0.o1();
                    break;
                }
                break;
            case 2:
                ov1Var.Bd();
                ov1Var.M7();
                gl.e0(ov1Var.A0, new ul1(ov1Var, (byte) 4));
                ov1Var.F5();
                rr1 rr1Var = ov1Var.m3;
                if (rr1Var != null) {
                    rr1Var.setTranslationX(ov1Var.m7() / 2.0f);
                }
                qr1 qr1Var = ov1Var.n3;
                if (qr1Var != null) {
                    qr1Var.setTranslationX(ov1Var.m7() / 2.0f);
                }
                FrameLayout frameLayout = ov1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(ov1Var.m7() / 2.0f);
                }
                ov1Var.d5();
                ov1Var.E5();
                break;
            case 3:
                b3c e0 = b3c.e0(-ov1Var.l6, 0L);
                e0.E = ov1Var;
                ov1Var.presentFragment(e0);
                break;
            case 4:
                ov1Var.Fc(true);
                break;
            case 5:
                int i = ov1.Ed;
                ov1Var.k5();
                break;
            case 6:
                int i2 = ov1.Ed;
                if (ov1Var.O1 == null) {
                    yc2 yc2Var2 = null;
                    for (int childCount = ov1Var.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = ov1Var.A0.getChildAt(childCount);
                        if ((childAt instanceof yc2) && (primaryMessageObject = (yc2Var = (yc2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            yc2Var2 = yc2Var;
                        }
                    }
                    ov1Var.Ub(yc2Var2);
                    break;
                }
                break;
            case 7:
                int i3 = ov1.Ed;
                ov1Var.gb();
                break;
            default:
                if (ov1Var.getParentLayout() != null) {
                    w4c.L0(ov1Var);
                    break;
                }
                break;
        }
    }
}
