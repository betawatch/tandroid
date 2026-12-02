// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class cp8 extends ulb implements av4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ av4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cp8(av4 av4Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = av4Var;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        av4 av4Var = this.d;
        switch (b) {
            case 0:
                cp8 cp8Var = new cp8(av4Var, wy2Var, (byte) 0);
                cp8Var.c = obj;
                return cp8Var;
            default:
                cp8 cp8Var2 = new cp8(av4Var, wy2Var, (byte) 1);
                cp8Var2.c = obj;
                return cp8Var2;
        }
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        tn7 tn7Var = (tn7) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((cp8) create(tn7Var, wy2Var)).invokeSuspend(gfcVar);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        av4 av4Var = this.d;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    k4f.b(obj);
                    tn7 tn7Var = (tn7) this.c;
                    this.b = true;
                    obj = av4Var.invoke(tn7Var, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (!z) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k4f.b(obj);
                }
                tn7 tn7Var2 = (tn7) obj;
                tn7Var2.getClass();
                ((AtomicBoolean) tn7Var2.b.b).set(true);
                return tn7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    k4f.b(obj);
                    tn7 tn7Var3 = new tn7(new LinkedHashMap(((tn7) this.c).a()), false);
                    this.c = tn7Var3;
                    this.b = true;
                    return av4Var.invoke(tn7Var3, this) == sz2Var ? sz2Var : tn7Var3;
                }
                if (!z2) {
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn7 tn7Var4 = (tn7) this.c;
                k4f.b(obj);
                return tn7Var4;
        }
    }
}
