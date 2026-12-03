// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ im1(bw1 bw1Var, String str, byte b) {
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
                    bw1Var.getMessagesController().L4(str, bw1Var.f);
                    break;
                } else {
                    bw1Var.getSendMessagesHelper().q0(ada.b("/start", bw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                bw1 bw1Var2 = this.b;
                String str2 = this.c;
                bw1Var2.getClass();
                bw1Var2.presentFragment(new j0d(str2));
                break;
            case 5:
                bw1 bw1Var3 = this.b;
                String str3 = this.c;
                String str4 = bw1Var3.getMessagesController().l4.Q1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                k11.w(bw1Var3.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            case 6:
                k11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 7:
                bw1 bw1Var4 = this.b;
                ol.g(this.c);
                b41.b0(bw1Var4).i(of6.M0(2131747009, null)).j();
                break;
            case 8:
                this.b.W8(this.c);
                break;
            case 9:
                k11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 10:
                bw1 bw1Var5 = this.b;
                ol.g(this.c);
                b41.b0(bw1Var5).i(of6.M0(2131747009, null)).j();
                break;
            default:
                k11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
