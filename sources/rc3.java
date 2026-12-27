// default package

import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rc3 extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc3(ara araVar, o13 o13Var) {
        super(2, o13Var);
        this.a = (byte) 2;
        this.b = araVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        switch (this.a) {
            case 0:
                rc3 rc3Var = new rc3(2, o13Var, (byte) 0);
                rc3Var.b = obj;
                return rc3Var;
            case 1:
                rc3 rc3Var2 = new rc3(2, o13Var, (byte) 1);
                rc3Var2.b = obj;
                return rc3Var2;
            default:
                return new rc3((ara) this.b, o13Var);
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        switch (b) {
            case 0:
                return ((rc3) create((sib) obj, (o13) obj2)).invokeSuspend(fceVar);
            case 1:
                ((rc3) create((String) obj, (o13) obj2)).invokeSuspend(fceVar);
                return fceVar;
            default:
                return ((rc3) create((ara) obj, (o13) obj2)).invokeSuspend(fceVar);
        }
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                c4h.b(obj);
                return Boolean.valueOf(!(((sib) this.b) instanceof gq4));
            case 1:
                c4h.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return fce.a;
            default:
                c4h.b(obj);
                return (ara) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rc3(int i, o13 o13Var, byte b) {
        super(i, o13Var);
        this.a = b;
    }
}
