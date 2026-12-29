// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cj1 extends ke8 {
    public final /* synthetic */ dj1 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj1(dj1 dj1Var, Context context, int i, long j, ule uleVar) {
        super(i, j, uleVar, context);
        this.K = dj1Var;
    }

    @Override // ke8
    public final void b(int i, boolean z) {
        super.b(i, z);
        dj1 dj1Var = this.K;
        TextView textView = dj1Var.d;
        if (textView != null) {
            textView.setTextColor(dj1Var.b.h.getTextColor());
        }
    }
}
