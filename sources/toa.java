// default package

import android.util.Log;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class toa extends alb implements hu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ xoa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ toa(xoa xoaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = xoaVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        xoa xoaVar = this.c;
        switch (b) {
            case 0:
                return new toa(xoaVar, dy2Var, (byte) 0);
            default:
                return new toa(xoaVar, dy2Var, (byte) 1);
        }
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
        }
        return ((toa) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, zy2] */
    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        jec jecVar = jec.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = zy2.a;
        xoa xoaVar = this.c;
        dy2 dy2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        l3f.b(obj);
                        return jecVar;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
                u07 u07Var = new u07(xoaVar.e.getData(), new soa(xoaVar, null), r2 == true ? 1 : 0, (byte) 29);
                f93 f93Var = new f93(xoaVar, (byte) 2);
                this.b = true;
                return u07Var.k(f93Var, this) == r4 ? r4 : jecVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        l3f.b(obj);
                        u83 u83Var = xoaVar.e;
                        voa voaVar = new voa(xoaVar, dy2Var, b2);
                        this.b = true;
                        if (u83Var.a(voaVar, this) == r4) {
                            jecVar = r4;
                        }
                    } else {
                        if (!z2) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l3f.b(obj);
                    }
                    return jecVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    lea leaVar = xoaVar.h;
                    if (leaVar == null) {
                        vu5.e("localSessionData");
                        throw null;
                    }
                    xoaVar.d.getClass();
                    xoaVar.h = lea.a(leaVar, null, uwb.a(), null, 5);
                    return jecVar;
                }
        }
    }
}
