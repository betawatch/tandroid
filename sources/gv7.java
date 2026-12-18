// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gv7 extends gyb implements l05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gv7(kv7 kv7Var, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.b = kv7Var;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        kv7 kv7Var = this.b;
        switch (b) {
            case 0:
                return new gv7(kv7Var, v03Var, (byte) 0);
            default:
                return new gv7(kv7Var, v03Var, (byte) 1);
        }
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        q13 q13Var = (q13) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
        }
        return ((gv7) create(q13Var, v03Var)).invokeSuspend(fscVar);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = iwa.b;
        kv7 kv7Var = this.b;
        wjf.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((iwa) kv7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((iwa) kv7Var.i.getValue()).a));
        }
    }
}
