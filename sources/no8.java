// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class no8 extends blb implements gu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ gu4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ no8(gu4 gu4Var, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.d = gu4Var;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        gu4 gu4Var = this.d;
        switch (b) {
            case 0:
                no8 no8Var = new no8(gu4Var, dy2Var, (byte) 0);
                no8Var.c = obj;
                return no8Var;
            default:
                no8 no8Var2 = new no8(gu4Var, dy2Var, (byte) 1);
                no8Var2.c = obj;
                return no8Var2;
        }
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        dn7 dn7Var = (dn7) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
        }
        return ((no8) create(dn7Var, dy2Var)).invokeSuspend(lecVar);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gu4 gu4Var = this.d;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    m3f.b(obj);
                    dn7 dn7Var = (dn7) this.c;
                    this.b = true;
                    obj = gu4Var.invoke(dn7Var, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (!z) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    m3f.b(obj);
                }
                dn7 dn7Var2 = (dn7) obj;
                dn7Var2.getClass();
                ((AtomicBoolean) dn7Var2.b.b).set(true);
                return dn7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    m3f.b(obj);
                    dn7 dn7Var3 = new dn7(new LinkedHashMap(((dn7) this.c).a()), false);
                    this.c = dn7Var3;
                    this.b = true;
                    return gu4Var.invoke(dn7Var3, this) == zy2Var ? zy2Var : dn7Var3;
                }
                if (!z2) {
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dn7 dn7Var4 = (dn7) this.c;
                m3f.b(obj);
                return dn7Var4;
        }
    }
}
