// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kuc implements ed, qhc, rhc {
    public final /* synthetic */ cwc a;

    public /* synthetic */ kuc(cwc cwcVar) {
        this.a = cwcVar;
    }

    @Override // rhc
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.b0(fdcVar, view));
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.a0((fdc) obj, (View) obj2);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        cwc cwcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            cwcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
