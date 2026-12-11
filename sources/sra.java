// default package

import android.util.Log;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sra extends hob implements rv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ wra c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sra(wra wraVar, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = wraVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        wra wraVar = this.c;
        switch (b) {
            case 0:
                return new sra(wraVar, dz2Var, (byte) 0);
            default:
                return new sra(wraVar, dz2Var, (byte) 1);
        }
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        yz2 yz2Var = (yz2) obj;
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
        }
        return ((sra) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, zz2] */
    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = zz2.a;
        wra wraVar = this.c;
        dz2 dz2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w6f.b(obj);
                        return mhcVar;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
                w27 w27Var = new w27(wraVar.e.getData(), new rra(wraVar, null), r2 == true ? 1 : 0, (byte) 28);
                ga3 ga3Var = new ga3(wraVar, (byte) 2);
                this.b = true;
                return w27Var.i(ga3Var, this) == r4 ? r4 : mhcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        w6f.b(obj);
                        v93 v93Var = wraVar.e;
                        ura uraVar = new ura(wraVar, dz2Var, b2);
                        this.b = true;
                        if (v93Var.a(uraVar, this) == r4) {
                            mhcVar = r4;
                        }
                    } else {
                        if (!z2) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        w6f.b(obj);
                    }
                    return mhcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    gha ghaVar = wraVar.h;
                    if (ghaVar == null) {
                        fx5.e("localSessionData");
                        throw null;
                    }
                    wraVar.d.getClass();
                    wraVar.h = gha.a(ghaVar, null, b0c.a(), null, 5);
                    return mhcVar;
                }
        }
    }
}
