// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ cs7(hs7 hs7Var, String str, byte b) {
        this.a = b;
        this.b = hs7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                q11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                hs7 hs7Var = this.b;
                ul.g(this.c);
                h41.b0(hs7Var.a).i(fg6.M0(2131746970, null)).j();
                break;
            case 2:
                q11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                hs7 hs7Var2 = this.b;
                ul.g(this.c);
                h41.b0(hs7Var2.a).i(fg6.M0(2131746970, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new e2d(this.c));
                break;
            case 5:
                hs7 hs7Var3 = this.b;
                String str = this.c;
                String str2 = hs7Var3.a().n4.R1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                q11.w(hs7Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                q11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                hs7 hs7Var4 = this.b;
                String str3 = this.c;
                rr7 rr7Var = hs7Var4.a;
                o.c(str3, rr7Var.getCurrentAccount(), (FrameLayout) rr7Var.getFragmentView(), null, hs7Var4.b);
                break;
        }
    }
}
