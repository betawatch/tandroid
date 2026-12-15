// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class imb extends ep5 {
    public final /* synthetic */ qmb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public imb(qmb qmbVar, Context context) {
        super(context);
        this.a = qmbVar;
    }

    @Override // ep5, android.view.View
    public final void invalidate() {
        super.invalidate();
        k40 k40Var = this.a.G0;
        if (k40Var != null) {
            k40Var.m();
        }
    }
}
