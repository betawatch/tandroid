// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class a44 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        wra wraVar = new wra(context, null);
        this.fragmentView = wraVar;
        return wraVar;
    }
}
