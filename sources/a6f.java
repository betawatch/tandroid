// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a6f extends zw5 {
    public final /* synthetic */ long t2;
    public final /* synthetic */ aa2 u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6f(aa2 aa2Var, Context context, int i, bm6 bm6Var, long j, e eVar, long j2) {
        super(context, i, bm6Var, j, eVar, null);
        this.u2 = aa2Var;
        this.t2 = j2;
    }

    @Override // zw5
    public final boolean I0() {
        iqb O0 = ((l6f) this.u2.c).getMessagesController().O0(Long.valueOf(this.t2));
        return O0 != null && gd2.y(3, O0);
    }
}
