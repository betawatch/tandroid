// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gvc implements md, nic, oic {
    public final /* synthetic */ xwc a;

    public /* synthetic */ gvc(xwc xwcVar) {
        this.a = xwcVar;
    }

    @Override // oic
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(becVar, view));
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((bec) obj, (View) obj2);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        xwc xwcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            xwcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
