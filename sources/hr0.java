// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class hr0 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new hr0());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ir0 ir0Var = (ir0) view;
        r8c r8cVar = (r8c) accVar.H;
        ir0Var.a.setText(r8cVar.b);
        ir0Var.b.setText(r8cVar.c);
        if (ir0Var.c != z) {
            ir0Var.invalidate();
        }
        ir0Var.c = z;
        ir0Var.setWillNotDraw(!z);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new ir0(context);
    }
}
