// default package

import android.util.Log;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nna extends vjb implements kt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ rna c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nna(rna rnaVar, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = rnaVar;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        rna rnaVar = this.c;
        switch (b) {
            case 0:
                return new nna(rnaVar, kx2Var, (byte) 0);
            default:
                return new nna(rnaVar, kx2Var, (byte) 1);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        fy2 fy2Var = (fy2) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
        }
        return ((nna) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = edc.a;
        byte b2 = 0;
        Object obj3 = gy2.a;
        rna rnaVar = this.c;
        kx2 kx2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e2f.b(obj);
                        return obj2;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                wn4 wn4Var = new wn4(rnaVar.e.getData(), new mna(rnaVar, null), b2);
                l83 l83Var = new l83(rnaVar, (byte) 2);
                this.b = true;
                return wn4Var.j(l83Var, this) == obj3 ? obj3 : obj2;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        e2f.b(obj);
                        a83 a83Var = rnaVar.e;
                        pna pnaVar = new pna(rnaVar, kx2Var, b2);
                        this.b = true;
                        if (a83Var.a(pnaVar, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e2f.b(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    hda hdaVar = rnaVar.h;
                    if (hdaVar == null) {
                        xt5.e("localSessionData");
                        throw null;
                    }
                    rnaVar.d.getClass();
                    rnaVar.h = hda.a(hdaVar, null, pvb.a(), null, 5);
                    return obj2;
                }
        }
    }
}
