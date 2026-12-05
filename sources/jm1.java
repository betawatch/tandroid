// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ jm1(bw1 bw1Var, String str, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bw1 bw1Var = this.b;
                String str = this.c;
                bw1Var.getClass();
                if (str != null && str.length() != 0) {
                    bw1Var.getMessagesController().N4(str, bw1Var.f);
                    break;
                } else {
                    bw1Var.getSendMessagesHelper().q0(iea.b("/start", bw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    break;
                }
                break;
            case 1:
                this.b.Ba(this.c);
                break;
            case 2:
                this.b.V8(this.c);
                break;
            case 3:
                this.b.sa(this.c, false);
                break;
            case 4:
                l11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 5:
                bw1 bw1Var2 = this.b;
                pl.g(this.c);
                c41.b0(bw1Var2).i(ag6.M0(2131746969, null)).j();
                break;
            case 6:
                this.b.W8(this.c);
                break;
            case 7:
                l11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 8:
                bw1 bw1Var3 = this.b;
                pl.g(this.c);
                c41.b0(bw1Var3).i(ag6.M0(2131746969, null)).j();
                break;
            case 9:
                bw1 bw1Var4 = this.b;
                String str2 = this.c;
                bw1Var4.getClass();
                bw1Var4.presentFragment(new x1d(str2));
                break;
            case 10:
                bw1 bw1Var5 = this.b;
                String str3 = this.c;
                String str4 = bw1Var5.getMessagesController().n4.R1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                l11.w(bw1Var5.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            default:
                l11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
