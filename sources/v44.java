// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class v44 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        psa psaVar = new psa(context, null);
        this.fragmentView = psaVar;
        return psaVar;
    }
}
