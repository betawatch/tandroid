// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class v44 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        psa psaVar = new psa(context, null);
        this.fragmentView = psaVar;
        return psaVar;
    }
}
