// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ead implements wd, wvc, xvc {
    public final /* synthetic */ vbd a;

    public /* synthetic */ ead(vbd vbdVar) {
        this.a = vbdVar;
    }

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(zqcVar, view));
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((zqc) obj, (View) obj2);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        vbd vbdVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            vbdVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
