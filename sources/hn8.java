// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hn8 extends vjb implements kt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ kt4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hn8(kt4 kt4Var, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.d = kt4Var;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        kt4 kt4Var = this.d;
        switch (b) {
            case 0:
                hn8 hn8Var = new hn8(kt4Var, kx2Var, (byte) 0);
                hn8Var.c = obj;
                return hn8Var;
            default:
                hn8 hn8Var2 = new hn8(kt4Var, kx2Var, (byte) 1);
                hn8Var2.c = obj;
                return hn8Var2;
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        dm7 dm7Var = (dm7) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
        }
        return ((hn8) create(dm7Var, kx2Var)).invokeSuspend(edcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        kt4 kt4Var = this.d;
        gy2 gy2Var = gy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    e2f.b(obj);
                    dm7 dm7Var = (dm7) this.c;
                    this.b = true;
                    obj = kt4Var.invoke(dm7Var, this);
                    if (obj == gy2Var) {
                        return gy2Var;
                    }
                } else {
                    if (!z) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e2f.b(obj);
                }
                dm7 dm7Var2 = (dm7) obj;
                dm7Var2.getClass();
                ((AtomicBoolean) dm7Var2.b.b).set(true);
                return dm7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    e2f.b(obj);
                    dm7 dm7Var3 = new dm7(new LinkedHashMap(((dm7) this.c).a()), false);
                    this.c = dm7Var3;
                    this.b = true;
                    return kt4Var.invoke(dm7Var3, this) == gy2Var ? gy2Var : dm7Var3;
                }
                if (!z2) {
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dm7 dm7Var4 = (dm7) this.c;
                e2f.b(obj);
                return dm7Var4;
        }
    }
}
