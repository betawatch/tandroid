// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class t54 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        pwa pwaVar = new pwa(context, null);
        this.fragmentView = pwaVar;
        return pwaVar;
    }
}
