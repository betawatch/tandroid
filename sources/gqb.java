// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gqb extends ei6 {
    public final /* synthetic */ iqb x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gqb(iqb iqbVar, Context context, float f) {
        super(context, f);
        this.x0 = iqbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
