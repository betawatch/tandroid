// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class t32 extends x86 {
    public final /* synthetic */ yr0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t32(yr0 yr0Var, Context context) {
        super(context);
        this.r = yr0Var;
    }

    @Override // x86
    public final int k(int i, View view) {
        return ep9.f(7.0f, ((v32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // x86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
