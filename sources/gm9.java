// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gm9 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new gm9());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        zi7 zi7Var = (zi7) view;
        zi7Var.a((TLObject) yrcVar.H, yrcVar.A, true);
        zi7Var.setOnClickListener(yrcVar.E);
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.C == yrcVar2.C;
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        zi7 zi7Var = new zi7(context);
        zi7Var.setBackground(d7c.L0(false));
        return zi7Var;
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.C == yrcVar2.C;
    }
}
