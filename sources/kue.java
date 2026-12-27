// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kue implements ve, cge, dge {
    public final /* synthetic */ bwe a;

    public /* synthetic */ kue(bwe bweVar) {
        this.a = bweVar;
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(zaeVar, view));
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((zae) obj, (View) obj2);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        bwe bweVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            bweVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
