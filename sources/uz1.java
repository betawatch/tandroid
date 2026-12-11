// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz1 implements ak, ud {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ uz1(xz1 xz1Var, View view, Object obj, String str, Object obj2, vt6 vt6Var, boolean z) {
        this.c = xz1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = vt6Var;
        this.b = z;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        zh2 zh2Var = (zh2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        zh2Var.getClass();
        zh2Var.y0(user.id, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, zh2Var.e1 == 1 ? 0 : 1, false);
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        ((xz1) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (vt6) this.h, this.b);
    }

    public /* synthetic */ uz1(zh2 zh2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = zh2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
