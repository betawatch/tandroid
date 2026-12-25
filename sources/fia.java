// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fia extends f19 {
    public final /* synthetic */ gia Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fia(gia giaVar, Context context) {
        super(2, null, context);
        this.Q = giaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        gia giaVar = this.Q;
        if (giaVar.getParent() instanceof View) {
            ((View) giaVar.getParent()).invalidate();
        }
    }
}
