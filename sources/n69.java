// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class n69 implements td {
    public final /* synthetic */ u69 a;

    public /* synthetic */ n69(u69 u69Var) {
        this.a = u69Var;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        u69 u69Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            u69Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
