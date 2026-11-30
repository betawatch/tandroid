// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ jl1(cv1 cv1Var, String str, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cv1 cv1Var = this.b;
                String str = this.c;
                cv1Var.getClass();
                if (str != null && str.length() != 0) {
                    cv1Var.getMessagesController().M4(str, cv1Var.f);
                    break;
                } else {
                    cv1Var.getSendMessagesHelper().q0(caa.b("/start", cv1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                cv1 cv1Var2 = this.b;
                String str2 = this.c;
                cv1Var2.getClass();
                cv1Var2.presentFragment(new zwc(str2));
                break;
            case 5:
                cv1 cv1Var3 = this.b;
                String str3 = this.c;
                String str4 = cv1Var3.getMessagesController().l4.O1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                n01.w(cv1Var3.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            case 6:
                n01.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 7:
                cv1 cv1Var4 = this.b;
                gl.g(this.c);
                e31.b0(cv1Var4).i(sc6.M0(2131747014, null)).j();
                break;
            case 8:
                this.b.W8(this.c);
                break;
            case 9:
                n01.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 10:
                cv1 cv1Var5 = this.b;
                gl.g(this.c);
                e31.b0(cv1Var5).i(sc6.M0(2131747014, null)).j();
                break;
            default:
                n01.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
