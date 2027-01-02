// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b19 implements te {
    public final /* synthetic */ h19 a;

    public /* synthetic */ b19(h19 h19Var) {
        this.a = h19Var;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        h19 h19Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            h19Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
