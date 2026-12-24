// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r18 b;
    public final /* synthetic */ String c;

    public /* synthetic */ m18(r18 r18Var, String str, byte b) {
        this.a = b;
        this.b = r18Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                m31.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                r18 r18Var = this.b;
                cn.g(this.c);
                d61.b0(r18Var.a).i(xo6.M0(2131746857, null)).j();
                break;
            case 2:
                m31.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                r18 r18Var2 = this.b;
                cn.g(this.c);
                d61.b0(r18Var2.a).i(xo6.M0(2131746857, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new thd(this.c));
                break;
            case 5:
                r18 r18Var3 = this.b;
                String str = this.c;
                String str2 = r18Var3.a().r4.V1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                m31.w(r18Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                m31.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                r18 r18Var4 = this.b;
                String str3 = this.c;
                c18 c18Var = r18Var4.a;
                o.c(str3, c18Var.getCurrentAccount(), (FrameLayout) c18Var.getFragmentView(), null, r18Var4.b);
                break;
        }
    }
}
