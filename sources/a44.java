// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class a44 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        wra wraVar = new wra(context, null);
        this.fragmentView = wraVar;
        return wraVar;
    }
}
