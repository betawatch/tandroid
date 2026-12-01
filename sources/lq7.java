// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ lq7(qq7 qq7Var, String str, byte b) {
        this.a = b;
        this.b = qq7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                y01.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                qq7 qq7Var = this.b;
                gl.g(this.c);
                p31.b0(qq7Var.a).i(ue6.M0(2131747012, null)).j();
                break;
            case 2:
                y01.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                qq7 qq7Var2 = this.b;
                gl.g(this.c);
                p31.b0(qq7Var2.a).i(ue6.M0(2131747012, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new pzc(this.c));
                break;
            case 5:
                qq7 qq7Var3 = this.b;
                String str = this.c;
                String str2 = qq7Var3.a().l4.P1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                y01.w(qq7Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                y01.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                qq7 qq7Var4 = this.b;
                String str3 = this.c;
                hq7 hq7Var = qq7Var4.a;
                o.c(str3, hq7Var.getCurrentAccount(), (FrameLayout) hq7Var.getFragmentView(), null, qq7Var4.b);
                break;
        }
    }
}
