// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hvc implements md, oic, pic {
    public final /* synthetic */ ywc a;

    public /* synthetic */ hvc(ywc ywcVar) {
        this.a = ywcVar;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(cecVar, view));
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((cec) obj, (View) obj2);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        ywc ywcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            ywcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
