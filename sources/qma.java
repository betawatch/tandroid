// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
