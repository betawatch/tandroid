// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nk6 b;

    public /* synthetic */ lk6(nk6 nk6Var, byte b) {
        this.a = b;
        this.b = nk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        nk6 nk6Var = this.b;
        switch (b) {
            case 0:
                g99 g99Var = nk6Var.e;
                g99Var.getAnimatedDrawable().J(0, false, false);
                g99Var.d();
                tj6 tj6Var = nk6Var.a;
                if (tj6Var != null) {
                    tj6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                nk6Var.x = false;
                while (true) {
                    jm2[] jm2VarArr = nk6Var.a.f;
                    if (i >= jm2VarArr.length) {
                        break;
                    } else {
                        jm2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                nk6Var.postDelayed(new lk6(nk6Var, (byte) 3), 150L);
                lk6 lk6Var = nk6Var.y;
                nk6Var.removeCallbacks(lk6Var);
                nk6Var.postDelayed(lk6Var, 3000L);
                nk6Var.x = true;
                break;
            default:
                tj6 tj6Var2 = nk6Var.a;
                tj6Var2.e = false;
                tj6Var2.f[0].requestFocus();
                while (true) {
                    jm2[] jm2VarArr2 = tj6Var2.f;
                    if (i >= jm2VarArr2.length) {
                        break;
                    } else {
                        jm2VarArr2[i].B(0.0f);
                        i++;
                    }
                }
        }
    }
}
