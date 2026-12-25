// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m33 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new m33());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        hka hkaVar = (hka) view;
        hkaVar.w = (TLRPC.TL_help_country) yrcVar.H;
        hkaVar.f();
        hkaVar.setDivider(z);
        hkaVar.c(yrcVar.e, false);
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.K(yrcVar2);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        hka hkaVar = new hka(context, z6cVar);
        hkaVar.setBackground(null);
        return hkaVar;
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.L(yrcVar2);
    }
}
