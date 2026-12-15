// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ tt7(yt7 yt7Var, String str, byte b) {
        this.a = b;
        this.b = yt7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                yt7 yt7Var = this.b;
                bm.g(this.c);
                m41.b0(yt7Var.a).i(fi6.M0(2131746937, null)).j();
                break;
            case 2:
                v11.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                yt7 yt7Var2 = this.b;
                bm.g(this.c);
                m41.b0(yt7Var2.a).i(fi6.M0(2131746937, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new j4d(this.c));
                break;
            case 5:
                yt7 yt7Var3 = this.b;
                String str = this.c;
                String str2 = yt7Var3.a().n4.P1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                v11.w(yt7Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                v11.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                yt7 yt7Var4 = this.b;
                String str3 = this.c;
                jt7 jt7Var = yt7Var4.a;
                o.c(str3, jt7Var.getCurrentAccount(), (FrameLayout) jt7Var.getFragmentView(), null, yt7Var4.b);
                break;
        }
    }
}
