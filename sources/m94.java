// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class m94 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        c5b c5bVar = new c5b(context, null);
        this.fragmentView = c5bVar;
        return c5bVar;
    }
}
