// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class iob extends rp5 {
    public final /* synthetic */ qob a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iob(qob qobVar, Context context) {
        super(context);
        this.a = qobVar;
    }

    @Override // rp5, android.view.View
    public final void invalidate() {
        super.invalidate();
        k40 k40Var = this.a.G0;
        if (k40Var != null) {
            k40Var.m();
        }
    }
}
