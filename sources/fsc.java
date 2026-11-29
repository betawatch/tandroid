// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fsc implements fe, pfc, qfc {
    public final /* synthetic */ ytc a;

    public /* synthetic */ fsc(ytc ytcVar) {
        this.a = ytcVar;
    }

    @Override // qfc
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(ebcVar, view));
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((ebc) obj, (View) obj2);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        ytc ytcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            ytcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
