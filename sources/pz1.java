// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz1 implements oj, md {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ pz1(sz1 sz1Var, View view, Object obj, String str, Object obj2, ls6 ls6Var, boolean z) {
        this.c = sz1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = ls6Var;
        this.b = z;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        rh2 rh2Var = (rh2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        TLObject tLObject = (TLObject) this.e;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        rh2Var.getClass();
        rh2Var.x0(user.id, tLObject, tL_chatAdminRights, tL_chatBannedRights, this.a, this.b, rh2Var.e1 == 1 ? 0 : 1, false);
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        ((sz1) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (ls6) this.h, this.b);
    }

    public /* synthetic */ pz1(rh2 rh2Var, TLRPC.User user, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = rh2Var;
        this.d = user;
        this.e = tLObject;
        this.f = tL_chatAdminRights;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
