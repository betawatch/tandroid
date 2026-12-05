// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lq8 extends hnb implements jv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ jv4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lq8(jv4 jv4Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = jv4Var;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        jv4 jv4Var = this.d;
        switch (b) {
            case 0:
                lq8 lq8Var = new lq8(jv4Var, wy2Var, (byte) 0);
                lq8Var.c = obj;
                return lq8Var;
            default:
                lq8 lq8Var2 = new lq8(jv4Var, wy2Var, (byte) 1);
                lq8Var2.c = obj;
                return lq8Var2;
        }
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        eo7 eo7Var = (eo7) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((lq8) create(eo7Var, wy2Var)).invokeSuspend(vgcVar);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        jv4 jv4Var = this.d;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    e6f.b(obj);
                    eo7 eo7Var = (eo7) this.c;
                    this.b = true;
                    obj = jv4Var.invoke(eo7Var, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6f.b(obj);
                }
                eo7 eo7Var2 = (eo7) obj;
                eo7Var2.getClass();
                ((AtomicBoolean) eo7Var2.b.b).set(true);
                return eo7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    e6f.b(obj);
                    eo7 eo7Var3 = new eo7(new LinkedHashMap(((eo7) this.c).a()), false);
                    this.c = eo7Var3;
                    this.b = true;
                    return jv4Var.invoke(eo7Var3, this) == sz2Var ? sz2Var : eo7Var3;
                }
                if (!z2) {
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                eo7 eo7Var4 = (eo7) this.c;
                e6f.b(obj);
                return eo7Var4;
        }
    }
}
