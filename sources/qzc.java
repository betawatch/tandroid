// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qzc implements vd, vmc, wmc {
    public final /* synthetic */ i1d a;

    public /* synthetic */ qzc(i1d i1dVar) {
        this.a = i1dVar;
    }

    @Override // wmc
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(gicVar, view));
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((gic) obj, (View) obj2);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        i1d i1dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            i1dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
