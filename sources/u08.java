// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y08 b;
    public final /* synthetic */ String c;

    public /* synthetic */ u08(y08 y08Var, String str, byte b) {
        this.a = b;
        this.b = y08Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f31.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                y08 y08Var = this.b;
                an.g(this.c);
                w51.b0(y08Var.a).i(oo6.M0(2131746860, null)).j();
                break;
            case 2:
                f31.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                y08 y08Var2 = this.b;
                an.g(this.c);
                w51.b0(y08Var2.a).i(oo6.M0(2131746860, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new nze(this.c));
                break;
            case 5:
                y08 y08Var3 = this.b;
                String str = this.c;
                String str2 = y08Var3.a().r4.W1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                f31.w(y08Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                f31.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                y08 y08Var4 = this.b;
                String str3 = this.c;
                k08 k08Var = y08Var4.a;
                o.c(str3, k08Var.getCurrentAccount(), (FrameLayout) k08Var.getFragmentView(), null, y08Var4.b);
                break;
        }
    }
}
