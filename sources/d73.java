// default package

import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class d73 extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d73(q8a q8aVar, iw2 iw2Var) {
        super(2, iw2Var);
        this.a = (byte) 2;
        this.b = q8aVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        switch (this.a) {
            case 0:
                d73 d73Var = new d73(2, iw2Var, (byte) 0);
                d73Var.b = obj;
                return d73Var;
            case 1:
                d73 d73Var2 = new d73(2, iw2Var, (byte) 1);
                d73Var2.b = obj;
                return d73Var2;
            default:
                return new d73((q8a) this.b, iw2Var);
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        switch (b) {
            case 0:
                return ((d73) create((jya) obj, (iw2) obj2)).invokeSuspend(egfVar);
            case 1:
                ((d73) create((String) obj, (iw2) obj2)).invokeSuspend(egfVar);
                return egfVar;
            default:
                return ((d73) create((q8a) obj, (iw2) obj2)).invokeSuspend(egfVar);
        }
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                d8i.b(obj);
                return Boolean.valueOf(!(((jya) this.b) instanceof hi4));
            case 1:
                d8i.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return egf.a;
            default:
                d8i.b(obj);
                return (q8a) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d73(int i, iw2 iw2Var, byte b) {
        super(i, iw2Var);
        this.a = b;
    }
}
