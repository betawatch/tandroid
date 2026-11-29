// default package

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class im8 extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ kt4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im8(kt4 kt4Var, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.d = kt4Var;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        kt4 kt4Var = this.d;
        switch (b) {
            case 0:
                im8 im8Var = new im8(kt4Var, fy2Var, (byte) 0);
                im8Var.c = obj;
                return im8Var;
            default:
                im8 im8Var2 = new im8(kt4Var, fy2Var, (byte) 1);
                im8Var2.c = obj;
                return im8Var2;
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        wl7 wl7Var = (wl7) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
        }
        return ((im8) create(wl7Var, fy2Var)).invokeSuspend(iccVar);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        kt4 kt4Var = this.d;
        bz2 bz2Var = bz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    w0f.b(obj);
                    wl7 wl7Var = (wl7) this.c;
                    this.b = true;
                    obj = kt4Var.invoke(wl7Var, this);
                    if (obj == bz2Var) {
                        return bz2Var;
                    }
                } else {
                    if (!z) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w0f.b(obj);
                }
                wl7 wl7Var2 = (wl7) obj;
                wl7Var2.getClass();
                ((AtomicBoolean) wl7Var2.b.b).set(true);
                return wl7Var2;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    w0f.b(obj);
                    wl7 wl7Var3 = new wl7(new LinkedHashMap(((wl7) this.c).a()), false);
                    this.c = wl7Var3;
                    this.b = true;
                    return kt4Var.invoke(wl7Var3, this) == bz2Var ? bz2Var : wl7Var3;
                }
                if (!z2) {
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wl7 wl7Var4 = (wl7) this.c;
                w0f.b(obj);
                return wl7Var4;
        }
    }
}
