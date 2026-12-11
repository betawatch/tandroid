// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ rm1(hw1 hw1Var, String str, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hw1 hw1Var = this.b;
                String str = this.c;
                hw1Var.getClass();
                if (str != null && str.length() != 0) {
                    hw1Var.getMessagesController().N4(str, hw1Var.f);
                    break;
                } else {
                    hw1Var.getSendMessagesHelper().q0(gfa.b("/start", hw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    break;
                }
                break;
            case 1:
                this.b.Ca(this.c);
                break;
            case 2:
                this.b.W8(this.c);
                break;
            case 3:
                this.b.ta(this.c, false);
                break;
            case 4:
                v11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 5:
                hw1 hw1Var2 = this.b;
                am.g(this.c);
                m41.b0(hw1Var2).i(jh6.M0(2131746953, null)).j();
                break;
            case 6:
                this.b.X8(this.c);
                break;
            case 7:
                v11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 8:
                hw1 hw1Var3 = this.b;
                am.g(this.c);
                m41.b0(hw1Var3).i(jh6.M0(2131746953, null)).j();
                break;
            case 9:
                hw1 hw1Var4 = this.b;
                String str2 = this.c;
                hw1Var4.getClass();
                hw1Var4.presentFragment(new p2d(str2));
                break;
            case 10:
                hw1 hw1Var5 = this.b;
                String str3 = this.c;
                String str4 = hw1Var5.getMessagesController().n4.Q1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                v11.w(hw1Var5.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            default:
                v11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
