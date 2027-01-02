// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ tl1(ku1 ku1Var, String str, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ku1 ku1Var = this.b;
                String str = this.c;
                ku1Var.getClass();
                if (str != null && str.length() != 0) {
                    ku1Var.getMessagesController().R4(ku1Var.f, str);
                    break;
                } else {
                    ku1Var.getSendMessagesHelper().q0(s6a.f("/start", ku1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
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
                ku1 ku1Var2 = this.b;
                String str2 = this.c;
                ku1Var2.getClass();
                ku1Var2.presentFragment(new b3g(str2));
                break;
            case 5:
                ku1 ku1Var3 = this.b;
                String str3 = this.c;
                String str4 = (String) ku1Var3.getMessagesController().r4.Y1.g;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                i4h.w(ku1Var3.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            case 6:
                i4h.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 7:
                ku1 ku1Var4 = this.b;
                pm.g(this.c);
                d41.b0(ku1Var4).i(md6.M0(2131746827, null)).j();
                break;
            case 8:
                this.b.h9(this.c);
                break;
            case 9:
                i4h.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 10:
                ku1 ku1Var5 = this.b;
                pm.g(this.c);
                d41.b0(ku1Var5).i(md6.M0(2131746827, null)).j();
                break;
            default:
                i4h.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
