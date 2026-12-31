// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy1 implements qk, te {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ oy1(ry1 ry1Var, View view, Object obj, String str, Object obj2, ds6 ds6Var, boolean z) {
        this.c = ry1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = ds6Var;
        this.b = z;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        ((ry1) this.c).B((View) this.d, this.e, this.a, this.f, z, i, i2, (ds6) this.h, this.b);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        ig2 ig2Var = (ig2) this.c;
        s8d s8dVar = (s8d) this.d;
        TLObject tLObject = (TLObject) this.e;
        jqb jqbVar = (jqb) this.f;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.h;
        ig2Var.getClass();
        ig2Var.E0(s8dVar.id, tLObject, jqbVar, tL_chatBannedRights, this.a, this.b, ig2Var.h1 == 1 ? 0 : 1, false);
    }

    public /* synthetic */ oy1(ig2 ig2Var, s8d s8dVar, TLObject tLObject, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z) {
        this.c = ig2Var;
        this.d = s8dVar;
        this.e = tLObject;
        this.f = jqbVar;
        this.h = tL_chatBannedRights;
        this.a = str;
        this.b = z;
    }
}
