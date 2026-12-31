// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class am1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ am1(wu1 wu1Var, String str, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wu1 wu1Var = this.b;
                String str = this.c;
                wu1Var.getClass();
                if (str != null && str.length() != 0) {
                    wu1Var.getMessagesController().R4(wu1Var.f, str);
                    break;
                } else {
                    wu1Var.getSendMessagesHelper().q0(fba.d("/start", wu1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                wu1 wu1Var2 = this.b;
                String str2 = this.c;
                wu1Var2.getClass();
                wu1Var2.presentFragment(new e3g(str2));
                break;
            case 5:
                wu1 wu1Var3 = this.b;
                String str3 = this.c;
                String str4 = (String) wu1Var3.getMessagesController().r4.Y1.g;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                j4h.w(wu1Var3.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            case 6:
                j4h.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 7:
                wu1 wu1Var4 = this.b;
                pm.g(this.c);
                j41.b0(wu1Var4).i(rf6.M0(2131746827, null)).j();
                break;
            case 8:
                this.b.h9(this.c);
                break;
            case 9:
                j4h.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 10:
                wu1 wu1Var5 = this.b;
                pm.g(this.c);
                j41.b0(wu1Var5).i(rf6.M0(2131746827, null)).j();
                break;
            default:
                j4h.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
