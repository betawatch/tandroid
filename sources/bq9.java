// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class bq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fq9 b;

    public /* synthetic */ bq9(fq9 fq9Var, byte b) {
        this.a = b;
        this.b = fq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fq9 fq9Var = this.b;
        switch (b) {
            case 0:
                fq9Var.T = null;
                fq9Var.J();
                break;
            default:
                boolean z = fq9Var.w;
                if (!z) {
                    ir9 ir9Var = fq9Var.R;
                    if (ir9Var == null) {
                        fq9Var.S = false;
                        if (!z && ir9Var == null) {
                            byte b2 = 3;
                            if (!fq9Var.J) {
                                fq9Var.J = true;
                                pm.h3(new eb6(fq9Var, (byte) 3));
                            }
                            ir9 ir9Var2 = new ir9(fq9Var.e, fq9Var.f, fq9Var.k(), new mq6((Object) fq9Var, (byte) 23));
                            fq9Var.R = ir9Var2;
                            hr9 hr9Var = fq9Var.X;
                            eq9 eq9Var = hr9Var != null ? new eq9(fq9Var, hr9Var) : null;
                            fq9Var.Y = eq9Var;
                            ir9Var2.l(eq9Var, null);
                            ir9 ir9Var3 = fq9Var.R;
                            float f = fq9Var.K;
                            ir9Var3.getClass();
                            ir9Var3.b.post(new tu(ir9Var3, f, (byte) 6));
                            fq9Var.R.k(a.o());
                            ir9 ir9Var4 = fq9Var.R;
                            ir9Var4.getClass();
                            ir9Var4.b.post(new dq9(ir9Var4, b2));
                            break;
                        }
                    } else if (fq9Var.S) {
                        fq9Var.S = false;
                        z01 z01Var = ir9Var.e;
                        Objects.requireNonNull(z01Var);
                        ir9Var.b.post(new i01(z01Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
