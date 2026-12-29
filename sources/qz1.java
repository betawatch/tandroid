// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz1 implements ok, re {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ qz1(tz1 tz1Var, View view, Object obj, String str, Object obj2, bw6 bw6Var, boolean z) {
        this.c = tz1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = bw6Var;
        this.b = z;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        ((tz1) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (bw6) this.h, this.b);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        vh2 vh2Var = (vh2) this.c;
        k2d k2dVar = (k2d) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        vh2Var.getClass();
        vh2Var.F0(k2dVar.id, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, vh2Var.h1 == 1 ? 0 : 1, false);
    }

    public /* synthetic */ qz1(vh2 vh2Var, k2d k2dVar, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = vh2Var;
        this.d = k2dVar;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
