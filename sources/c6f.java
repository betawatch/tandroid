// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c6f extends xu5 {
    public final /* synthetic */ long t2;
    public final /* synthetic */ wq1 u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6f(wq1 wq1Var, Context context, int i, xj6 xj6Var, long j, e eVar, long j2) {
        super(context, i, xj6Var, j, eVar, null);
        this.u2 = wq1Var;
        this.t2 = j2;
    }

    @Override // xu5
    public final boolean I0() {
        jlb O0 = ((n6f) this.u2.c).getMessagesController().O0(Long.valueOf(this.t2));
        return O0 != null && lc2.y(3, O0);
    }
}
