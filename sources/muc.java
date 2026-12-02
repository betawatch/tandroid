// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class muc implements ed, thc, uhc {
    public final /* synthetic */ dwc a;

    public /* synthetic */ muc(dwc dwcVar) {
        this.a = dwcVar;
    }

    @Override // uhc
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(hdcVar, view));
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((hdc) obj, (View) obj2);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        dwc dwcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            dwcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
