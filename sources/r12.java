// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r12 implements cl, we {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ r12(u12 u12Var, View view, Object obj, String str, Object obj2, a27 a27Var, boolean z) {
        this.c = u12Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = a27Var;
        this.b = z;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        ((u12) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (a27) this.h, this.b);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        qk2 qk2Var = (qk2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        qk2Var.getClass();
        qk2Var.F0(user.id, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, qk2Var.h1 == 1 ? 0 : 1, false);
    }

    public /* synthetic */ r12(qk2 qk2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = qk2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
