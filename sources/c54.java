// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class c54 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        bva bvaVar = new bva(context, null);
        this.fragmentView = bvaVar;
        return bvaVar;
    }
}
