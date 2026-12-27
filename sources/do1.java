// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ do1(rx1 rx1Var, String str, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                rx1 rx1Var = this.b;
                String str = this.c;
                rx1Var.getClass();
                if (str != null && str.length() != 0) {
                    rx1Var.getMessagesController().T4(str, rx1Var.f);
                    break;
                } else {
                    rx1Var.getSendMessagesHelper().q0(upa.b("/start", rx1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                rx1 rx1Var2 = this.b;
                String str2 = this.c;
                rx1Var2.getClass();
                rx1Var2.presentFragment(new c1f(str2));
                break;
            case 5:
                rx1 rx1Var3 = this.b;
                String str3 = this.c;
                String str4 = rx1Var3.getMessagesController().r4.X1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                g31.w(rx1Var3.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            case 6:
                g31.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 7:
                rx1 rx1Var4 = this.b;
                an.g(this.c);
                x51.b0(rx1Var4).i(qo6.M0(2131746860, null)).j();
                break;
            case 8:
                this.b.h9(this.c);
                break;
            case 9:
                g31.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 10:
                rx1 rx1Var5 = this.b;
                an.g(this.c);
                x51.b0(rx1Var5).i(qo6.M0(2131746860, null)).j();
                break;
            default:
                g31.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
