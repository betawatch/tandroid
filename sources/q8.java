// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class q8 implements td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w8 b;

    public /* synthetic */ q8(w8 w8Var, byte b) {
        this.a = b;
        this.b = w8Var;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        w8 w8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    w8Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                im6 im6Var = new im6();
                im6Var.G = (byte) 2;
                w8Var.presentFragment(im6Var, true);
                break;
        }
    }
}
