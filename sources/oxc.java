// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class oxc implements ud, vkc, wkc {
    public final /* synthetic */ hzc a;

    public /* synthetic */ oxc(hzc hzcVar) {
        this.a = hzcVar;
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(ggcVar, view));
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((ggc) obj, (View) obj2);
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        hzc hzcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            hzcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
