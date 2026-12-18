// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t02 implements ck, wd {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ t02(w02 w02Var, View view, Object obj, String str, Object obj2, p07 p07Var, boolean z) {
        this.c = w02Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = p07Var;
        this.b = z;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        ((w02) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (p07) this.h, this.b);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        mj2 mj2Var = (mj2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        mj2Var.getClass();
        mj2Var.F0(user.id, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, mj2Var.h1 == 1 ? 0 : 1, false);
    }

    public /* synthetic */ t02(mj2 mj2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = mj2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
