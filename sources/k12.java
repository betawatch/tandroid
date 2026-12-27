// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k12 implements bl, ve {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ k12(n12 n12Var, View view, Object obj, String str, Object obj2, t17 t17Var, boolean z) {
        this.c = n12Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = t17Var;
        this.b = z;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        ((n12) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (t17) this.h, this.b);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        hk2 hk2Var = (hk2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        hk2Var.getClass();
        hk2Var.F0(user.id, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, hk2Var.h1 == 1 ? 0 : 1, false);
    }

    public /* synthetic */ k12(hk2 hk2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = hk2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
