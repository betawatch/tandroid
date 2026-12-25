// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class p12 implements cl, we {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ p12(s12 s12Var, View view, Object obj, String str, Object obj2, l17 l17Var, boolean z) {
        this.c = s12Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = l17Var;
        this.b = z;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        ((s12) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (l17) this.h, this.b);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ok2 ok2Var = (ok2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        ok2Var.getClass();
        ok2Var.F0(user.id, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, ok2Var.h1 == 1 ? 0 : 1, false);
    }

    public /* synthetic */ p12(ok2 ok2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = ok2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
