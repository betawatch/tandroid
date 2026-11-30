// default package

import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gma extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ kma c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gma(kma kmaVar, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = kmaVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        kma kmaVar = this.c;
        switch (b) {
            case 0:
                return new gma(kmaVar, ix2Var, (byte) 0);
            default:
                return new gma(kmaVar, ix2Var, (byte) 1);
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        dy2 dy2Var = (dy2) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
        }
        return ((gma) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = xbc.a;
        byte b2 = 0;
        Object obj3 = ey2.a;
        kma kmaVar = this.c;
        ix2 ix2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        k0f.b(obj);
                        return obj2;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                rn4 rn4Var = new rn4(kmaVar.e.getData(), new fma(kmaVar, null), b2);
                i83 i83Var = new i83(kmaVar, (byte) 2);
                this.b = true;
                return rn4Var.k(i83Var, this) == obj3 ? obj3 : obj2;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        k0f.b(obj);
                        x73 x73Var = kmaVar.e;
                        ima imaVar = new ima(kmaVar, ix2Var, b2);
                        this.b = true;
                        if (x73Var.a(imaVar, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        k0f.b(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    bca bcaVar = kmaVar.h;
                    if (bcaVar == null) {
                        us5.e("localSessionData");
                        throw null;
                    }
                    kmaVar.d.getClass();
                    kmaVar.h = bca.a(bcaVar, null, iub.a(), null, 5);
                    return obj2;
                }
        }
    }
}
