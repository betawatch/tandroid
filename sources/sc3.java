// default package

import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sc3 extends b0c implements k15 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc3(zra zraVar, p13 p13Var) {
        super(2, p13Var);
        this.a = (byte) 2;
        this.b = zraVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        switch (this.a) {
            case 0:
                sc3 sc3Var = new sc3(2, p13Var, (byte) 0);
                sc3Var.b = obj;
                return sc3Var;
            case 1:
                sc3 sc3Var2 = new sc3(2, p13Var, (byte) 1);
                sc3Var2.b = obj;
                return sc3Var2;
            default:
                return new sc3((zra) this.b, p13Var);
        }
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        switch (b) {
            case 0:
                return ((sc3) create((rjb) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 1:
                ((sc3) create((String) obj, (p13) obj2)).invokeSuspend(rdeVar);
                return rdeVar;
            default:
                return ((sc3) create((zra) obj, (p13) obj2)).invokeSuspend(rdeVar);
        }
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                q5h.b(obj);
                return Boolean.valueOf(!(((rjb) this.b) instanceof hq4));
            case 1:
                q5h.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return rde.a;
            default:
                q5h.b(obj);
                return (zra) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sc3(int i, p13 p13Var, byte b) {
        super(i, p13Var);
        this.a = b;
    }
}
