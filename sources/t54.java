// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class t54 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        nwa nwaVar = new nwa(context, null);
        this.fragmentView = nwaVar;
        return nwaVar;
    }
}
