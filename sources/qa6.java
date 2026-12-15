// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qa6 extends jt8 {
    public final /* synthetic */ cb6 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa6(cb6 cb6Var, Context context, ayb aybVar) {
        super(aybVar, context, true);
        this.S = cb6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
