// default package

import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qa3 extends fqb implements jw4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa3(tia tiaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.a = (byte) 2;
        this.b = tiaVar;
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
                return new qa3((tia) this.b, qz2Var);
        }
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        switch (b) {
            case 0:
                return ((qa3) create((hab) obj, (qz2) obj2)).invokeSuspend(qjcVar);
            case 1:
                ((qa3) create((String) obj, (qz2) obj2)).invokeSuspend(qjcVar);
                return qjcVar;
            default:
                return ((qa3) create((tia) obj, (qz2) obj2)).invokeSuspend(qjcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                e9f.b(obj);
                return Boolean.valueOf(!(((hab) this.b) instanceof tl4));
            case 1:
                e9f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return qjc.a;
            default:
                e9f.b(obj);
                return (tia) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qa3(int i, qz2 qz2Var, byte b) {
        super(i, qz2Var);
        this.a = b;
    }
}
