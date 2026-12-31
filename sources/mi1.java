// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mi1 extends t98 {
    public final /* synthetic */ ni1 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi1(ni1 ni1Var, Context context, int i, long j, wue wueVar) {
        super(i, j, wueVar, context);
        this.K = ni1Var;
    }

    @Override // t98
    public final void b(int i, boolean z) {
        super.b(i, z);
        ni1 ni1Var = this.K;
        TextView textView = ni1Var.d;
        if (textView != null) {
            textView.setTextColor(ni1Var.b.h.getTextColor());
        }
    }
}
