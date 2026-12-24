// default package

import android.util.Log;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class la3 extends lsb implements ow4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la3(pka pkaVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.a = (byte) 2;
        this.b = pkaVar;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        switch (this.a) {
            case 0:
                la3 la3Var = new la3(2, nz2Var, (byte) 0);
                la3Var.b = obj;
                return la3Var;
            case 1:
                la3 la3Var2 = new la3(2, nz2Var, (byte) 1);
                la3Var2.b = obj;
                return la3Var2;
            default:
                return new la3((pka) this.b, nz2Var);
        }
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        switch (b) {
            case 0:
                return ((la3) create((acb) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 1:
                ((la3) create((String) obj, (nz2) obj2)).invokeSuspend(emcVar);
                return emcVar;
            default:
                return ((la3) create((pka) obj, (nz2) obj2)).invokeSuspend(emcVar);
        }
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                icf.b(obj);
                return Boolean.valueOf(!(((acb) this.b) instanceof pl4));
            case 1:
                icf.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return emc.a;
            default:
                icf.b(obj);
                return (pka) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ la3(int i, nz2 nz2Var, byte b) {
        super(i, nz2Var);
        this.a = b;
    }
}
