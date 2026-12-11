// default package

import android.util.Log;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ca3 extends hob implements rv4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca3(dha dhaVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.a = (byte) 2;
        this.b = dhaVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        switch (this.a) {
            case 0:
                ca3 ca3Var = new ca3(2, dz2Var, (byte) 0);
                ca3Var.b = obj;
                return ca3Var;
            case 1:
                ca3 ca3Var2 = new ca3(2, dz2Var, (byte) 1);
                ca3Var2.b = obj;
                return ca3Var2;
            default:
                return new ca3((dha) this.b, dz2Var);
        }
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        switch (b) {
            case 0:
                return ((ca3) create((o8b) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            case 1:
                ((ca3) create((String) obj, (dz2) obj2)).invokeSuspend(mhcVar);
                return mhcVar;
            default:
                return ((ca3) create((dha) obj, (dz2) obj2)).invokeSuspend(mhcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                w6f.b(obj);
                return Boolean.valueOf(!(((o8b) this.b) instanceof el4));
            case 1:
                w6f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return mhc.a;
            default:
                w6f.b(obj);
                return (dha) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca3(int i, dz2 dz2Var, byte b) {
        super(i, dz2Var);
        this.a = b;
    }
}
