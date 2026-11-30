// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g66 extends zn8 {
    public final /* synthetic */ s66 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g66(s66 s66Var, Context context, trb trbVar) {
        super(trbVar, context, true);
        this.S = s66Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.a2) {
            return;
        }
        super.invalidate();
    }
}
