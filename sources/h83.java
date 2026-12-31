// default package

import android.util.Log;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h83 extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h83(dda ddaVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.a = (byte) 2;
        this.b = ddaVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        switch (this.a) {
            case 0:
                h83 h83Var = new h83(2, hx2Var, (byte) 0);
                h83Var.b = obj;
                return h83Var;
            case 1:
                h83 h83Var2 = new h83(2, hx2Var, (byte) 1);
                h83Var2.b = obj;
                return h83Var2;
            default:
                return new h83((dda) this.b, hx2Var);
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        switch (b) {
            case 0:
                return ((h83) create((i3b) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 1:
                ((h83) create((String) obj, (hx2) obj2)).invokeSuspend(fgfVar);
                return fgfVar;
            default:
                return ((h83) create((dda) obj, (hx2) obj2)).invokeSuspend(fgfVar);
        }
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                x7i.b(obj);
                return Boolean.valueOf(!(((i3b) this.b) instanceof bk4));
            case 1:
                x7i.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return fgf.a;
            default:
                x7i.b(obj);
                return (dda) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h83(int i, hx2 hx2Var, byte b) {
        super(i, hx2Var);
        this.a = b;
    }
}
