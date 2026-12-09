// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ um1(kw1 kw1Var, String str, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                kw1 kw1Var = this.b;
                String str = this.c;
                kw1Var.getClass();
                if (str != null && str.length() != 0) {
                    kw1Var.getMessagesController().N4(str, kw1Var.f);
                    break;
                } else {
                    kw1Var.getSendMessagesHelper().q0(ofa.b("/start", kw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                v11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 5:
                kw1 kw1Var2 = this.b;
                bm.g(this.c);
                m41.b0(kw1Var2).i(kh6.M0(2131746961, null)).j();
                break;
            case 6:
                this.b.W8(this.c);
                break;
            case 7:
                v11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 8:
                kw1 kw1Var3 = this.b;
                bm.g(this.c);
                m41.b0(kw1Var3).i(kh6.M0(2131746961, null)).j();
                break;
            case 9:
                kw1 kw1Var4 = this.b;
                String str2 = this.c;
                kw1Var4.getClass();
                kw1Var4.presentFragment(new a3d(str2));
                break;
            case 10:
                kw1 kw1Var5 = this.b;
                String str3 = this.c;
                String str4 = kw1Var5.getMessagesController().n4.R1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                v11.w(kw1Var5.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            default:
                v11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
