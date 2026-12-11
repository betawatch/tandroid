// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;

    public /* synthetic */ jq1(hw1 hw1Var, byte b) {
        this.a = b;
        this.b = hw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ws1 ws1Var;
        td2 td2Var;
        ca7 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.l5();
                break;
            case 1:
                hw1Var.X4();
                break;
            case 2:
                if (!e.hasSheets(hw1Var) && (ws1Var = hw1Var.a0) != null) {
                    ws1Var.setFieldFocused(true);
                    hw1Var.a0.n1();
                    break;
                }
                break;
            case 3:
                hw1Var.Gd();
                hw1Var.O7();
                am.e0(hw1Var.A0, new qm1(hw1Var, (byte) 5));
                hw1Var.H5();
                ns1 ns1Var = hw1Var.m3;
                if (ns1Var != null) {
                    ns1Var.setTranslationX(hw1Var.o7() / 2.0f);
                }
                ms1 ms1Var = hw1Var.n3;
                if (ms1Var != null) {
                    ms1Var.setTranslationX(hw1Var.o7() / 2.0f);
                }
                FrameLayout frameLayout = hw1Var.f1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(hw1Var.o7() / 2.0f);
                }
                hw1Var.f5();
                hw1Var.G5();
                break;
            case 4:
                f6c g0 = f6c.g0(-hw1Var.l6, 0L);
                g0.E = hw1Var;
                hw1Var.presentFragment(g0);
                break;
            case 5:
                FrameLayout.LayoutParams e = b1f.e(-1, -2, 87);
                e.bottomMargin = hw1Var.a0.getMeasuredHeight();
                hw1Var.m1.addView(hw1Var.N1, e);
                hw1Var.N1.setTranslationY(-am.n);
                hw1Var.N1.p(0.0f, hw1Var.a0.getEmojiButton().getX() + am.M(22.0f));
                hw1Var.N1.w();
                break;
            case 6:
                int i = hw1.Qd;
                hw1Var.m5();
                break;
            case 7:
                int i2 = hw1.Qd;
                if (hw1Var.O1 == null) {
                    td2 td2Var2 = null;
                    for (int childCount = hw1Var.A0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = hw1Var.A0.getChildAt(childCount);
                        if ((childAt instanceof td2) && (primaryMessageObject = (td2Var = (td2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            td2Var2 = td2Var;
                        }
                    }
                    hw1Var.Xb(td2Var2);
                    break;
                }
                break;
            case 8:
                int i3 = hw1.Qd;
                hw1Var.ib();
                break;
            default:
                if (hw1Var.getParentLayout() != null) {
                    z7c.N0(hw1Var);
                    break;
                }
                break;
        }
    }
}
