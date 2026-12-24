// default package

import android.util.Log;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ad3 extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad3(hsa hsaVar, x13 x13Var) {
        super(2, x13Var);
        this.a = (byte) 2;
        this.b = hsaVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        switch (this.a) {
            case 0:
                ad3 ad3Var = new ad3(2, x13Var, (byte) 0);
                ad3Var.b = obj;
                return ad3Var;
            case 1:
                ad3 ad3Var2 = new ad3(2, x13Var, (byte) 1);
                ad3Var2.b = obj;
                return ad3Var2;
            default:
                return new ad3((hsa) this.b, x13Var);
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        switch (b) {
            case 0:
                return ((ad3) create((yjb) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 1:
                ((ad3) create((String) obj, (x13) obj2)).invokeSuspend(nucVar);
                return nucVar;
            default:
                return ((ad3) create((hsa) obj, (x13) obj2)).invokeSuspend(nucVar);
        }
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                jmf.b(obj);
                return Boolean.valueOf(!(((yjb) this.b) instanceof qq4));
            case 1:
                jmf.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return nuc.a;
            default:
                jmf.b(obj);
                return (hsa) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ad3(int i, x13 x13Var, byte b) {
        super(i, x13Var);
        this.a = b;
    }
}
