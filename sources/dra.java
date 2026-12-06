// default package

import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dra extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ hra c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dra(hra hraVar, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = hraVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        hra hraVar = this.c;
        switch (b) {
            case 0:
                return new dra(hraVar, bz2Var, (byte) 0);
            default:
                return new dra(hraVar, bz2Var, (byte) 1);
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        wz2 wz2Var = (wz2) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
        }
        return ((dra) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, xz2] */
    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        chc chcVar = chc.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = xz2.a;
        hra hraVar = this.c;
        bz2 bz2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        i6f.b(obj);
                        return chcVar;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                e27 e27Var = new e27(hraVar.e.getData(), new cra(hraVar, null), r2 == true ? 1 : 0, (byte) 28);
                da3 da3Var = new da3(hraVar, (byte) 2);
                this.b = true;
                return e27Var.j(da3Var, this) == r4 ? r4 : chcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        i6f.b(obj);
                        s93 s93Var = hraVar.e;
                        fra fraVar = new fra(hraVar, bz2Var, b2);
                        this.b = true;
                        if (s93Var.a(fraVar, this) == r4) {
                            chcVar = r4;
                        }
                    } else {
                        if (!z2) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i6f.b(obj);
                    }
                    return chcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    tga tgaVar = hraVar.h;
                    if (tgaVar == null) {
                        dw5.e("localSessionData");
                        throw null;
                    }
                    hraVar.d.getClass();
                    hraVar.h = tga.a(tgaVar, null, mzb.a(), null, 5);
                    return chcVar;
                }
        }
    }
}
