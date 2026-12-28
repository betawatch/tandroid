// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lmf implements re, b8f, c8f {
    public final /* synthetic */ cof a;

    public /* synthetic */ lmf(cof cofVar) {
        this.a = cofVar;
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(d3fVar, view));
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((d3f) obj, (View) obj2);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        cof cofVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            cofVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
