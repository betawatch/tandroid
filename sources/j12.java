// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j12 implements bl, ve {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ j12(m12 m12Var, View view, Object obj, String str, Object obj2, f17 f17Var, boolean z) {
        this.c = m12Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = f17Var;
        this.b = z;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        ((m12) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (f17) this.h, this.b);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        gk2 gk2Var = (gk2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        gk2Var.getClass();
        gk2Var.F0(user.id, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, gk2Var.h1 == 1 ? 0 : 1, false);
    }

    public /* synthetic */ j12(gk2 gk2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = gk2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
