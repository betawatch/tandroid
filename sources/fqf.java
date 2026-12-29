// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class fqf implements re, sbf, tbf {
    public final /* synthetic */ wrf a;

    public /* synthetic */ fqf(wrf wrfVar) {
        this.a = wrfVar;
    }

    @Override // tbf
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(v6fVar, view));
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((v6f) obj, (View) obj2);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        wrf wrfVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            wrfVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
