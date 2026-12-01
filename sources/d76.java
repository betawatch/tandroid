// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d76 extends ep8 {
    public final /* synthetic */ p76 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d76(p76 p76Var, Context context, ysb ysbVar) {
        super(ysbVar, context, true);
        this.S = p76Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
