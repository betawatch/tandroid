// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class h98 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i98 b;

    public /* synthetic */ h98(i98 i98Var, byte b) {
        this.a = b;
        this.b = i98Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (r4.b.contains(java.lang.Long.valueOf(r9.id)) == false) goto L28;
     */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        t98 t98Var;
        o98 o98Var;
        byte b = this.a;
        i98 i98Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                o98 o98Var2 = i98Var.e;
                fwc fwcVar = num.intValue() == 0 ? null : (fwc) o98Var2.Q.get(num);
                o98Var2.O = fwcVar;
                w98 w98Var = o98Var2.t0;
                kh9 kh9Var = o98Var2.N;
                if (fwcVar != null) {
                    if (kh9Var != null) {
                        break;
                    }
                    i = ((e) w98Var).currentAccount;
                    kh9 kh9Var2 = new kh9(i, o98Var2.O.id, new h98(i98Var, (byte) 2));
                    kh9Var2.y = true;
                    o98Var2.N = kh9Var2;
                    kh9Var2.r(false);
                } else if (kh9Var != null) {
                    kh9Var.i();
                    o98Var2.N = null;
                }
                o98Var2.e();
                (w98Var.M.getCurrentPosition() == 1 ? w98Var.n : w98Var.h).d();
                break;
            case 1:
                o98 o98Var3 = i98Var.e;
                o98Var3.h = ((Integer) obj).intValue();
                o98Var3.r = null;
                o98Var3.s = null;
                o98Var3.M = null;
                o98Var3.j(true);
                o98Var3.i();
                o98Var3.f(true);
                n98 n98Var = o98Var3.H;
                if (n98Var != null) {
                    n98Var.invalidate();
                }
                w98 w98Var2 = o98Var3.t0;
                o98 o98Var4 = w98Var2.n;
                if (o98Var4 != null && (t98Var = o98Var4.a) != null && (o98Var = w98Var2.h) != null) {
                    t98Var.a(o98Var.h);
                    break;
                }
                break;
            default:
                i98Var.e.d();
                break;
        }
    }
}
