// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pi1 extends f98 {
    public final /* synthetic */ qi1 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi1(qi1 qi1Var, Context context, int i, long j, stb stbVar) {
        super(i, j, stbVar, context);
        this.H = qi1Var;
    }

    @Override // f98
    public final void b(int i, boolean z) {
        super.b(i, z);
        qi1 qi1Var = this.H;
        TextView textView = qi1Var.d;
        if (textView != null) {
            textView.setTextColor(qi1Var.b.h.getTextColor());
        }
    }
}
