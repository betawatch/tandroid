// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fi1 extends a78 {
    public final /* synthetic */ gi1 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi1(gi1 gi1Var, Context context, int i, long j, ave aveVar) {
        super(i, j, aveVar, context);
        this.K = gi1Var;
    }

    @Override // a78
    public final void b(int i, boolean z) {
        super.b(i, z);
        gi1 gi1Var = this.K;
        TextView textView = gi1Var.d;
        if (textView != null) {
            textView.setTextColor(gi1Var.b.h.getTextColor());
        }
    }
}
