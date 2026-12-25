// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class du0 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new du0());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        eu0 eu0Var = (eu0) view;
        qoc qocVar = (qoc) yrcVar.H;
        eu0Var.a.setText(qocVar.b);
        eu0Var.b.setText(qocVar.c);
        if (eu0Var.c != z) {
            eu0Var.invalidate();
        }
        eu0Var.c = z;
        eu0Var.setWillNotDraw(!z);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new eu0(context);
    }
}
