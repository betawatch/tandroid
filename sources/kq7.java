// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ kq7(pq7 pq7Var, String str, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                y01.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                pq7 pq7Var = this.b;
                gl.g(this.c);
                p31.b0(pq7Var.a).i(ve6.M0(2131747014, null)).j();
                break;
            case 2:
                y01.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                pq7 pq7Var2 = this.b;
                gl.g(this.c);
                p31.b0(pq7Var2.a).i(ve6.M0(2131747014, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new nzc(this.c));
                break;
            case 5:
                pq7 pq7Var3 = this.b;
                String str = this.c;
                String str2 = pq7Var3.a().l4.P1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                y01.w(pq7Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                y01.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                pq7 pq7Var4 = this.b;
                String str3 = this.c;
                gq7 gq7Var = pq7Var4.a;
                o.c(str3, gq7Var.getCurrentAccount(), (FrameLayout) gq7Var.getFragmentView(), null, pq7Var4.b);
                break;
        }
    }
}
