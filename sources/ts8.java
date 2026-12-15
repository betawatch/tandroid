// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ts8 extends fqb implements jw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ jw4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ts8(jw4 jw4Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.d = jw4Var;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        jw4 jw4Var = this.d;
        switch (b) {
            case 0:
                ts8 ts8Var = new ts8(jw4Var, qz2Var, (byte) 0);
                ts8Var.c = obj;
                return ts8Var;
            default:
                ts8 ts8Var2 = new ts8(jw4Var, qz2Var, (byte) 1);
                ts8Var2.c = obj;
                return ts8Var2;
        }
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        gq7 gq7Var = (gq7) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((ts8) create(gq7Var, qz2Var)).invokeSuspend(qjcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        jw4 jw4Var = this.d;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    e9f.b(obj);
                    gq7 gq7Var = (gq7) this.c;
                    this.b = true;
                    obj = jw4Var.invoke(gq7Var, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (!z) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e9f.b(obj);
                }
                gq7 gq7Var2 = (gq7) obj;
                gq7Var2.getClass();
                ((AtomicBoolean) gq7Var2.b.a).set(true);
                return gq7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    e9f.b(obj);
                    gq7 gq7Var3 = new gq7(new LinkedHashMap(((gq7) this.c).a()), false);
                    this.c = gq7Var3;
                    this.b = true;
                    return jw4Var.invoke(gq7Var3, this) == m03Var ? m03Var : gq7Var3;
                }
                if (!z2) {
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gq7 gq7Var4 = (gq7) this.c;
                e9f.b(obj);
                return gq7Var4;
        }
    }
}
