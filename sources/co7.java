// default package

import android.net.Uri;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ co7(go7 go7Var, String str, byte b) {
        this.a = b;
        this.b = go7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                n01.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 1:
                go7 go7Var = this.b;
                gl.g(this.c);
                e31.b0(go7Var.a).i(sc6.M0(2131747014, null)).j();
                break;
            case 2:
                n01.u(this.b.a.getParentActivity(), "tel:".concat(this.c));
                break;
            case 3:
                go7 go7Var2 = this.b;
                gl.g(this.c);
                e31.b0(go7Var2.a).i(sc6.M0(2131747014, null)).j();
                break;
            case 4:
                this.b.a.presentFragment(new zwc(this.c));
                break;
            case 5:
                go7 go7Var3 = this.b;
                String str = this.c;
                String str2 = go7Var3.a().l4.O1.f;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                n01.w(go7Var3.a.getParentActivity(), str2 + Uri.encode(str), false);
                break;
            case 6:
                n01.u(this.b.a.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
            default:
                go7 go7Var4 = this.b;
                String str3 = this.c;
                zn7 zn7Var = go7Var4.a;
                o.c(str3, zn7Var.getCurrentAccount(), (FrameLayout) zn7Var.getFragmentView(), null, go7Var4.b);
                break;
        }
    }
}
