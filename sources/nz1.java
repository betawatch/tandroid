// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz1 implements bk, vd {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ nz1(qz1 qz1Var, View view, Object obj, String str, Object obj2, xv6 xv6Var, boolean z) {
        this.c = qz1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = xv6Var;
        this.b = z;
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        ((qz1) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (xv6) this.h, this.b);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        ji2 ji2Var = (ji2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        ji2Var.getClass();
        ji2Var.y0(user.id, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, ji2Var.e1 == 1 ? 0 : 1, false);
    }

    public /* synthetic */ nz1(ji2 ji2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = ji2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
