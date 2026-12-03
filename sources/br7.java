// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class br7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ br7(gr7 gr7Var, String str, byte b) {
        this.a = b;
        this.b = gr7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                k11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                gr7 gr7Var = this.b;
                ol.g(this.c);
                b41.b0(gr7Var.a).i(pf6.M0(2131747009, null)).j();
                break;
            case 2:
                k11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                gr7 gr7Var2 = this.b;
                ol.g(this.c);
                b41.b0(gr7Var2.a).i(pf6.M0(2131747009, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new k0d(this.c));
                break;
            case 5:
                gr7 gr7Var3 = this.b;
                String str = this.c;
                String str2 = gr7Var3.a().l4.P1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                k11.w(gr7Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                k11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                gr7 gr7Var4 = this.b;
                String str3 = this.c;
                xq7 xq7Var = gr7Var4.a;
                o.c(str3, xq7Var.getCurrentAccount(), (FrameLayout) xq7Var.getFragmentView(), null, gr7Var4.b);
                break;
        }
    }
}
