// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aua extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new aua());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        Object obj = yrcVar.H;
        if (obj instanceof q89) {
            q89 q89Var = (q89) obj;
            ((cua) view).b(yrcVar.m, q89Var.d, q89Var.e, z);
        } else if (obj instanceof pp7) {
            ((cua) view).a(yrcVar.m, ((pp7) obj).b, true, z);
        }
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new cua(context);
    }
}
