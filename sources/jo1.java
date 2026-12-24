// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ jo1(yx1 yx1Var, String str, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yx1 yx1Var = this.b;
                String str = this.c;
                yx1Var.getClass();
                if (str != null && str.length() != 0) {
                    yx1Var.getMessagesController().R4(str, yx1Var.f);
                    break;
                } else {
                    yx1Var.getSendMessagesHelper().q0(cqa.b("/start", yx1Var.p6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    break;
                }
                break;
            case 1:
                this.b.Ia(this.c);
                break;
            case 2:
                this.b.c9(this.c);
                break;
            case 3:
                this.b.za(this.c, false);
                break;
            case 4:
                yx1 yx1Var2 = this.b;
                String str2 = this.c;
                yx1Var2.getClass();
                yx1Var2.presentFragment(new thd(str2));
                break;
            case 5:
                yx1 yx1Var3 = this.b;
                String str3 = this.c;
                String str4 = yx1Var3.getMessagesController().r4.V1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                m31.w(yx1Var3.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            case 6:
                m31.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 7:
                yx1 yx1Var4 = this.b;
                cn.g(this.c);
                d61.b0(yx1Var4).i(xo6.M0(2131746857, null)).j();
                break;
            case 8:
                this.b.d9(this.c);
                break;
            case 9:
                m31.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 10:
                yx1 yx1Var5 = this.b;
                cn.g(this.c);
                d61.b0(yx1Var5).i(xo6.M0(2131746857, null)).j();
                break;
            default:
                m31.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
