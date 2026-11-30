// default package

import android.app.Activity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cj1 extends va9 {
    public final /* synthetic */ gj1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj1(gj1 gj1Var, Activity activity, trb trbVar, kj1 kj1Var) {
        super(activity, trbVar, kj1Var);
        this.d0 = gj1Var;
    }

    @Override // umc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.d0.x.Q0 && super.canScrollHorizontally(i);
    }
}
