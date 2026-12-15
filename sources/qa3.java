// default package

import android.util.Log;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qa3 extends spb implements ew4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa3(nia niaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.a = (byte) 2;
        this.b = niaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        switch (this.a) {
            case 0:
                qa3 qa3Var = new qa3(2, qz2Var, (byte) 0);
                qa3Var.b = obj;
                return qa3Var;
            case 1:
                qa3 qa3Var2 = new qa3(2, qz2Var, (byte) 1);
                qa3Var2.b = obj;
                return qa3Var2;
            default:
                return new qa3((nia) this.b, qz2Var);
        }
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        switch (b) {
            case 0:
                return ((qa3) create((bab) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            case 1:
                ((qa3) create((String) obj, (qz2) obj2)).invokeSuspend(fjcVar);
                return fjcVar;
            default:
                return ((qa3) create((nia) obj, (qz2) obj2)).invokeSuspend(fjcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                q8f.b(obj);
                return Boolean.valueOf(!(((bab) this.b) instanceof ql4));
            case 1:
                q8f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return fjc.a;
            default:
                q8f.b(obj);
                return (nia) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qa3(int i, qz2 qz2Var, byte b) {
        super(i, qz2Var);
        this.a = b;
    }
}
