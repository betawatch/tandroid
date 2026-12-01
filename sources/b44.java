// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class b44 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        vra vraVar = new vra(context, null);
        this.fragmentView = vraVar;
        return vraVar;
    }
}
