// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class loa extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ oqa q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public loa(oqa oqaVar, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.q0 = oqaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int e(int i) {
        return this.q0.g1(i);
    }
}
