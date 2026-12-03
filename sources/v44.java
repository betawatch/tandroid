// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class v44 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        osa osaVar = new osa(context, null);
        this.fragmentView = osaVar;
        return osaVar;
    }
}
