// default package

import android.util.Log;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d93 extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d93(eca ecaVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.a = (byte) 2;
        this.b = ecaVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        switch (this.a) {
            case 0:
                d93 d93Var = new d93(2, fy2Var, (byte) 0);
                d93Var.b = obj;
                return d93Var;
            case 1:
                d93 d93Var2 = new d93(2, fy2Var, (byte) 1);
                d93Var2.b = obj;
                return d93Var2;
            default:
                return new d93((eca) this.b, fy2Var);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                return ((d93) create((c3b) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 1:
                ((d93) create((String) obj, (fy2) obj2)).invokeSuspend(iccVar);
                return iccVar;
            default:
                return ((d93) create((eca) obj, (fy2) obj2)).invokeSuspend(iccVar);
        }
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                w0f.b(obj);
                return Boolean.valueOf(!(((c3b) this.b) instanceof yi4));
            case 1:
                w0f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return icc.a;
            default:
                w0f.b(obj);
                return (eca) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d93(int i, fy2 fy2Var, byte b) {
        super(i, fy2Var);
        this.a = b;
    }
}
