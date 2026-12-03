// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
