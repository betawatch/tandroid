// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class r54 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        oya oyaVar = new oya(context, null);
        this.fragmentView = oyaVar;
        return oyaVar;
    }
}
