// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qma extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ uoa q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qma(uoa uoaVar, Context context, stb stbVar) {
        super(context, stbVar);
        this.q0 = uoaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int e(int i) {
        return this.q0.c1(i);
    }
}
