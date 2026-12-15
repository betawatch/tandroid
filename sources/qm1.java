// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ qm1(gw1 gw1Var, String str, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gw1 gw1Var = this.b;
                String str = this.c;
                gw1Var.getClass();
                if (str != null && str.length() != 0) {
                    gw1Var.getMessagesController().N4(str, gw1Var.f);
                    break;
                } else {
                    gw1Var.getSendMessagesHelper().q0(lga.b("/start", gw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    break;
                }
                break;
            case 1:
                this.b.ya(this.c);
                break;
            case 2:
                this.b.S8(this.c);
                break;
            case 3:
                this.b.pa(this.c, false);
                break;
            case 4:
                v11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 5:
                gw1 gw1Var2 = this.b;
                bm.g(this.c);
                m41.b0(gw1Var2).i(fi6.M0(2131746937, null)).j();
                break;
            case 6:
                this.b.T8(this.c);
                break;
            case 7:
                v11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 8:
                gw1 gw1Var3 = this.b;
                bm.g(this.c);
                m41.b0(gw1Var3).i(fi6.M0(2131746937, null)).j();
                break;
            case 9:
                gw1 gw1Var4 = this.b;
                String str2 = this.c;
                gw1Var4.getClass();
                gw1Var4.presentFragment(new j4d(str2));
                break;
            case 10:
                gw1 gw1Var5 = this.b;
                String str3 = this.c;
                String str4 = gw1Var5.getMessagesController().n4.P1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                v11.w(gw1Var5.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            default:
                v11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
