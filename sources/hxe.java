// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hxe extends l06 {
    public final /* synthetic */ long t2;
    public final /* synthetic */ jxe u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hxe(jxe jxeVar, Context context, int i, sp6 sp6Var, long j, e eVar, long j2) {
        super(context, i, sp6Var, j, eVar, null);
        this.u2 = jxeVar;
        this.t2 = j2;
    }

    @Override // l06
    public final boolean I0() {
        bxb O0 = this.u2.b.getMessagesController().O0(Long.valueOf(this.t2));
        return O0 != null && qe2.y(3, O0);
    }
}
