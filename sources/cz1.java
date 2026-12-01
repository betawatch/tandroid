// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz1 implements gj, ed {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ cz1(fz1 fz1Var, View view, Object obj, String str, Object obj2, sr6 sr6Var, boolean z) {
        this.c = fz1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = sr6Var;
        this.b = z;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        eh2 eh2Var = (eh2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        eh2Var.getClass();
        eh2Var.w0(user.id, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, eh2Var.e1 == 1 ? 0 : 1, false);
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ((fz1) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (sr6) this.h, this.b);
    }

    public /* synthetic */ cz1(eh2 eh2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = eh2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
