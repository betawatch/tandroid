// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh9 implements we {
    public final /* synthetic */ mh9 a;

    public /* synthetic */ fh9(mh9 mh9Var) {
        this.a = mh9Var;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        mh9 mh9Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            mh9Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
