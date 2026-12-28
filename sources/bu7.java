// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gu7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ bu7(gu7 gu7Var, String str, byte b) {
        this.a = b;
        this.b = gu7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.a.presentFragment(new nrf(this.c));
                break;
            case 1:
                gu7 gu7Var = this.b;
                String str = this.c;
                st7 st7Var = gu7Var.a;
                l.c(str, st7Var.getCurrentAccount(), (FrameLayout) st7Var.getFragmentView(), null, gu7Var.b);
                break;
            case 2:
                e21.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                gu7 gu7Var2 = this.b;
                nm.g(this.c);
                u41.b0(gu7Var2.a).i(ki6.M0(2131746860, null)).j();
                break;
            case 4:
                e21.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 5:
                gu7 gu7Var3 = this.b;
                nm.g(this.c);
                u41.b0(gu7Var3.a).i(ki6.M0(2131746860, null)).j();
                break;
            case 6:
                gu7 gu7Var4 = this.b;
                String str2 = this.c;
                String str3 = (String) gu7Var4.a().r4.W1.g;
                if (TextUtils.isEmpty(str3)) {
                    str3 = "https://tonviewer.com/";
                } else if (!str3.endsWith("/")) {
                    str3 = str3.concat("/");
                }
                e21.w(gu7Var4.a.getParentActivity(), str3 + Uri.encode(str2), false);
                break;
            default:
                e21.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
