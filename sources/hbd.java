// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class hbd implements we, axc, bxc {
    public final /* synthetic */ ycd a;

    public /* synthetic */ hbd(ycd ycdVar) {
        this.a = ycdVar;
    }

    @Override // bxc
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(yrcVar, view));
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((yrc) obj, (View) obj2);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ycd ycdVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            ycdVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
