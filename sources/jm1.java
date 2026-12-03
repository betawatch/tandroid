// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ jm1(cw1 cw1Var, String str, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cw1 cw1Var = this.b;
                String str = this.c;
                cw1Var.getClass();
                if (str != null && str.length() != 0) {
                    cw1Var.getMessagesController().N4(str, cw1Var.f);
                    break;
                } else {
                    cw1Var.getSendMessagesHelper().q0(bda.b("/start", cw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                cw1 cw1Var2 = this.b;
                pl.g(this.c);
                c41.b0(cw1Var2).i(qf6.M0(2131747009, null)).j();
                break;
            case 6:
                this.b.W8(this.c);
                break;
            case 7:
                l11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 8:
                cw1 cw1Var3 = this.b;
                pl.g(this.c);
                c41.b0(cw1Var3).i(qf6.M0(2131747009, null)).j();
                break;
            case 9:
                cw1 cw1Var4 = this.b;
                String str2 = this.c;
                cw1Var4.getClass();
                cw1Var4.presentFragment(new k0d(str2));
                break;
            case 10:
                cw1 cw1Var5 = this.b;
                String str3 = this.c;
                String str4 = cw1Var5.getMessagesController().n4.Q1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                l11.w(cw1Var5.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            default:
                l11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
