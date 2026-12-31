// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class a44 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        cqa cqaVar = new cqa(context, null);
        this.fragmentView = cqaVar;
        return cqaVar;
    }
}
