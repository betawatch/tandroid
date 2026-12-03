// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class qi1 extends f98 {
    public final /* synthetic */ ri1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi1(ri1 ri1Var, Context context, int i, long j, stb stbVar) {
        super(i, j, stbVar, context);
        this.H = ri1Var;
    }

    @Override // f98
    public final void b(int i, boolean z) {
        super.b(i, z);
        ri1 ri1Var = this.H;
        TextView textView = ri1Var.d;
        if (textView != null) {
            textView.setTextColor(ri1Var.b.h.getTextColor());
        }
    }
}
