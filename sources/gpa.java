// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gpa extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ kra q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gpa(kra kraVar, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.q0 = kraVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int e(int i) {
        return this.q0.g1(i);
    }
}
