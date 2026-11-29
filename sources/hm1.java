// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ hm1(zv1 zv1Var, String str, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zv1 zv1Var = this.b;
                String str = this.c;
                zv1Var.getClass();
                if (str != null && str.length() != 0) {
                    zv1Var.getMessagesController().N4(str, zv1Var.f);
                    break;
                } else {
                    zv1Var.getSendMessagesHelper().q0(haa.b("/start", zv1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                zv1 zv1Var2 = this.b;
                String str2 = this.c;
                zv1Var2.getClass();
                zv1Var2.presentFragment(new jxc(str2));
                break;
            case 5:
                zv1 zv1Var3 = this.b;
                String str3 = this.c;
                String str4 = zv1Var3.getMessagesController().m4.O1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                m11.w(zv1Var3.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            case 6:
                m11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 7:
                zv1 zv1Var4 = this.b;
                hm.g(this.c);
                d41.b0(zv1Var4).i(nd6.M0(2131746990, null)).j();
                break;
            case 8:
                this.b.X8(this.c);
                break;
            case 9:
                m11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 10:
                zv1 zv1Var5 = this.b;
                hm.g(this.c);
                d41.b0(zv1Var5).i(nd6.M0(2131746990, null)).j();
                break;
            default:
                m11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
