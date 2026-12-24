// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b3d implements vd, aqc, bqc {
    public final /* synthetic */ s4d a;

    public /* synthetic */ b3d(s4d s4dVar) {
        this.a = s4dVar;
    }

    @Override // bqc
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(ykcVar, view));
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((ykc) obj, (View) obj2);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        s4d s4dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            s4dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
