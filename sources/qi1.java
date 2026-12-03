// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
