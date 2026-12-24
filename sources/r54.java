// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class r54 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        oya oyaVar = new oya(context, null);
        this.fragmentView = oyaVar;
        return oyaVar;
    }
}
