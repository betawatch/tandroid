// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz1 implements ok, re {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ pz1(sz1 sz1Var, View view, Object obj, String str, Object obj2, uu6 uu6Var, boolean z) {
        this.c = sz1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = uu6Var;
        this.b = z;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        ((sz1) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (uu6) this.h, this.b);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        uh2 uh2Var = (uh2) this.c;
        qzc qzcVar = (qzc) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        uh2Var.getClass();
        uh2Var.F0(qzcVar.id, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, uh2Var.h1 == 1 ? 0 : 1, false);
    }

    public /* synthetic */ pz1(uh2 uh2Var, qzc qzcVar, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = uh2Var;
        this.d = qzcVar;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
