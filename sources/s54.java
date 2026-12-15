// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class s54 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        mwa mwaVar = new mwa(context, null);
        this.fragmentView = mwaVar;
        return mwaVar;
    }
}
