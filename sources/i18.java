// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m18 b;
    public final /* synthetic */ String c;

    public /* synthetic */ i18(m18 m18Var, String str, byte b) {
        this.a = b;
        this.b = m18Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                g31.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                m18 m18Var = this.b;
                an.g(this.c);
                x51.b0(m18Var.a).i(qo6.M0(2131746860, null)).j();
                break;
            case 2:
                g31.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                m18 m18Var2 = this.b;
                an.g(this.c);
                x51.b0(m18Var2.a).i(qo6.M0(2131746860, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new c1f(this.c));
                break;
            case 5:
                m18 m18Var3 = this.b;
                String str = this.c;
                String str2 = m18Var3.a().r4.X1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                g31.w(m18Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                g31.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                m18 m18Var4 = this.b;
                String str3 = this.c;
                y08 y08Var = m18Var4.a;
                o.c(str3, y08Var.getCurrentAccount(), (FrameLayout) y08Var.getFragmentView(), null, m18Var4.b);
                break;
        }
    }
}
