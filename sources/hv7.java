// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ hv7(ov7 ov7Var, String str, byte b) {
        this.a = b;
        this.b = ov7Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.k(new gvf(this.c));
                break;
            case 1:
                ov7 ov7Var = this.b;
                String str = this.c;
                String str2 = (String) ov7Var.d().r4.Y1.g;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                f21.w(ov7Var.a.getContext(), str2 + Uri.encode(str), false);
                break;
            case 2:
                ov7 ov7Var2 = this.b;
                String str3 = this.c;
                ov7Var2.a();
                f21.u(ov7Var2.a.getContext(), "https://fragment.com/username/".concat(str3));
                break;
            case 3:
                f21.u(this.b.a.getContext(), "tel:".concat(this.c));
                break;
            case 4:
                ov7 ov7Var3 = this.b;
                nm.g(this.c);
                ov7Var3.c().i(fj6.M0(2131746827, null)).j();
                break;
            case 5:
                f21.u(this.b.a.getContext(), "tel:".concat(this.c));
                break;
            default:
                ov7 ov7Var4 = this.b;
                nm.g(this.c);
                ov7Var4.c().i(fj6.M0(2131746827, null)).j();
                break;
        }
    }
}
