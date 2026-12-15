// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class t0b extends tjc {
    public final /* synthetic */ y0b Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0b(y0b y0bVar, eg9 eg9Var, Context context, int i, gr8 gr8Var, ayb aybVar) {
        super(eg9Var, context, i, 0, true, gr8Var, aybVar);
        this.Q = y0bVar;
    }

    @Override // tjc, jg9
    public final void t(fh9 fh9Var, int i) {
        super.t(fh9Var, i);
        View view = fh9Var.a;
        if (view instanceof w0b) {
            w0b w0bVar = (w0b) view;
            u0b u0bVar = w0bVar.w;
            boolean V0 = this.Q.V0(u0bVar);
            w0bVar.c.g(V0, false);
            w0bVar.r.a(V0, false);
            w0bVar.setOnClickListener(new ly8(this, u0bVar, (byte) 19));
        }
    }
}
