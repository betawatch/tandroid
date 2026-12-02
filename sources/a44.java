// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class a44 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        wra wraVar = new wra(context, null);
        this.fragmentView = wraVar;
        return wraVar;
    }
}
