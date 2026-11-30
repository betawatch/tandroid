// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ip7(np7 np7Var, String str, byte b) {
        this.a = b;
        this.b = np7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                n01.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                np7 np7Var = this.b;
                hl.g(this.c);
                e31.b0(np7Var.a).i(xd6.M0(2131747014, null)).j();
                break;
            case 2:
                n01.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                np7 np7Var2 = this.b;
                hl.g(this.c);
                e31.b0(np7Var2.a).i(xd6.M0(2131747014, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new kyc(this.c));
                break;
            case 5:
                np7 np7Var3 = this.b;
                String str = this.c;
                String str2 = np7Var3.a().l4.P1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                n01.w(np7Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                n01.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                np7 np7Var4 = this.b;
                String str3 = this.c;
                ep7 ep7Var = np7Var4.a;
                o.c(str3, ep7Var.getCurrentAccount(), (FrameLayout) ep7Var.getFragmentView(), null, np7Var4.b);
                break;
        }
    }
}
