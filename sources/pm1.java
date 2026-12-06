// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ pm1(gw1 gw1Var, String str, byte b) {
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
                    gw1Var.getSendMessagesHelper().q0(tea.b("/start", gw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                q11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 5:
                gw1 gw1Var2 = this.b;
                ul.g(this.c);
                h41.b0(gw1Var2).i(fg6.M0(2131746970, null)).j();
                break;
            case 6:
                this.b.W8(this.c);
                break;
            case 7:
                q11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 8:
                gw1 gw1Var3 = this.b;
                ul.g(this.c);
                h41.b0(gw1Var3).i(fg6.M0(2131746970, null)).j();
                break;
            case 9:
                gw1 gw1Var4 = this.b;
                String str2 = this.c;
                gw1Var4.getClass();
                gw1Var4.presentFragment(new e2d(str2));
                break;
            case 10:
                gw1 gw1Var5 = this.b;
                String str3 = this.c;
                String str4 = gw1Var5.getMessagesController().n4.R1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                q11.w(gw1Var5.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            default:
                q11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
