// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ cv7(hv7 hv7Var, String str, byte b) {
        this.a = b;
        this.b = hv7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                s11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                hv7 hv7Var = this.b;
                bm.g(this.c);
                j41.b0(hv7Var.a).i(wi6.M0(2131746888, null)).j();
                break;
            case 2:
                s11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                hv7 hv7Var2 = this.b;
                bm.g(this.c);
                j41.b0(hv7Var2.a).i(wi6.M0(2131746888, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new e8d(this.c));
                break;
            case 5:
                hv7 hv7Var3 = this.b;
                String str = this.c;
                String str2 = hv7Var3.a().n4.V1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                s11.w(hv7Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                s11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                hv7 hv7Var4 = this.b;
                String str3 = this.c;
                su7 su7Var = hv7Var4.a;
                o.c(str3, su7Var.getCurrentAccount(), (FrameLayout) su7Var.getFragmentView(), null, hv7Var4.b);
                break;
        }
    }
}
