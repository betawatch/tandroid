// default package

import android.content.Context;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ofa extends ScrollSlidingTextTabStrip {
    public final /* synthetic */ yga u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ofa(yga ygaVar, Context context, ave aveVar) {
        super(context, aveVar);
        this.u0 = ygaVar;
    }

    @Override // org.telegram.ui.Components.ScrollSlidingTextTabStrip
    public final int f(int i) {
        return this.u0.j1(i);
    }
}
