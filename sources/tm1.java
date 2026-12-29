// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ tm1(yv1 yv1Var, String str, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yv1 yv1Var = this.b;
                String str = this.c;
                yv1Var.getClass();
                if (str != null && str.length() != 0) {
                    yv1Var.getMessagesController().R4(yv1Var.f, str);
                    break;
                } else {
                    yv1Var.getSendMessagesHelper().q0(mha.c("/start", yv1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                yv1 yv1Var2 = this.b;
                String str2 = this.c;
                yv1Var2.getClass();
                yv1Var2.presentFragment(new gvf(str2));
                break;
            case 5:
                yv1 yv1Var3 = this.b;
                String str3 = this.c;
                String str4 = (String) yv1Var3.getMessagesController().r4.Y1.g;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                f21.w(yv1Var3.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            case 6:
                f21.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 7:
                yv1 yv1Var4 = this.b;
                nm.g(this.c);
                v41.b0(yv1Var4).i(fj6.M0(2131746827, null)).j();
                break;
            case 8:
                this.b.h9(this.c);
                break;
            case 9:
                f21.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 10:
                yv1 yv1Var5 = this.b;
                nm.g(this.c);
                v41.b0(yv1Var5).i(fj6.M0(2131746827, null)).j();
                break;
            default:
                f21.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
