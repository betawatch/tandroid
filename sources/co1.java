// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ co1(qx1 qx1Var, String str, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qx1 qx1Var = this.b;
                String str = this.c;
                qx1Var.getClass();
                if (str != null && str.length() != 0) {
                    qx1Var.getMessagesController().T4(str, qx1Var.f);
                    break;
                } else {
                    qx1Var.getSendMessagesHelper().q0(voa.b("/start", qx1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    break;
                }
                break;
            case 1:
                this.b.Ma(this.c);
                break;
            case 2:
                this.b.g9(this.c);
                break;
            case 3:
                this.b.Da(this.c, false);
                break;
            case 4:
                qx1 qx1Var2 = this.b;
                String str2 = this.c;
                qx1Var2.getClass();
                qx1Var2.presentFragment(new nze(str2));
                break;
            case 5:
                qx1 qx1Var3 = this.b;
                String str3 = this.c;
                String str4 = qx1Var3.getMessagesController().r4.W1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                f31.w(qx1Var3.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            case 6:
                f31.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 7:
                qx1 qx1Var4 = this.b;
                an.g(this.c);
                w51.b0(qx1Var4).i(oo6.M0(2131746860, null)).j();
                break;
            case 8:
                this.b.h9(this.c);
                break;
            case 9:
                f31.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 10:
                qx1 qx1Var5 = this.b;
                an.g(this.c);
                w51.b0(qx1Var5).i(oo6.M0(2131746860, null)).j();
                break;
            default:
                f31.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
