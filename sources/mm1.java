// default package

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mm1(zv1 zv1Var, String str, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zv1 zv1Var = this.b;
                String str = this.c;
                zv1Var.getClass();
                if (str != null && str.length() != 0) {
                    zv1Var.getMessagesController().P4(str, zv1Var.f);
                    break;
                } else {
                    zv1Var.getSendMessagesHelper().q0(nia.b("/start", zv1Var.m6, null, null, null, false, null, null, null, true, 0, 0, null, false));
                    break;
                }
                break;
            case 1:
                this.b.Aa(this.c);
                break;
            case 2:
                this.b.U8(this.c);
                break;
            case 3:
                this.b.ra(this.c, false);
                break;
            case 4:
                zv1 zv1Var2 = this.b;
                String str2 = this.c;
                zv1Var2.getClass();
                zv1Var2.presentFragment(new e8d(str2));
                break;
            case 5:
                zv1 zv1Var3 = this.b;
                String str3 = this.c;
                String str4 = zv1Var3.getMessagesController().n4.V1.f;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "https://tonviewer.com/";
                } else if (!str4.endsWith("/")) {
                    str4 = str4.concat("/");
                }
                s11.w(zv1Var3.getParentActivity(), str4 + Uri.encode(str3), false);
                break;
            case 6:
                s11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 7:
                zv1 zv1Var4 = this.b;
                bm.g(this.c);
                j41.b0(zv1Var4).i(wi6.M0(2131746888, null)).j();
                break;
            case 8:
                this.b.V8(this.c);
                break;
            case 9:
                s11.u(this.b.getParentActivity(), "tel:".concat(this.c));
                break;
            case 10:
                zv1 zv1Var5 = this.b;
                bm.g(this.c);
                j41.b0(zv1Var5).i(wi6.M0(2131746888, null)).j();
                break;
            default:
                s11.u(this.b.getParentActivity(), "https://fragment.com/username/".concat(this.c));
                break;
        }
    }
}
