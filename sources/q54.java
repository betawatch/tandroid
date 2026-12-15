// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class q54 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        jwa jwaVar = new jwa(context, null);
        this.fragmentView = jwaVar;
        return jwaVar;
    }
}
