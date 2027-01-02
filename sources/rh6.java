// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th6 b;

    public /* synthetic */ rh6(th6 th6Var, byte b) {
        this.a = b;
        this.b = th6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        th6 th6Var = this.b;
        switch (b) {
            case 0:
                p39 p39Var = th6Var.e;
                p39Var.getAnimatedDrawable().J(0, false, false);
                p39Var.d();
                xg6 xg6Var = th6Var.a;
                if (xg6Var != null) {
                    xg6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                th6Var.x = false;
                while (true) {
                    zj2[] zj2VarArr = th6Var.a.f;
                    if (i >= zj2VarArr.length) {
                        break;
                    } else {
                        zj2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                th6Var.postDelayed(new rh6(th6Var, (byte) 3), 150L);
                rh6 rh6Var = th6Var.y;
                th6Var.removeCallbacks(rh6Var);
                th6Var.postDelayed(rh6Var, 3000L);
                th6Var.x = true;
                break;
            default:
                xg6 xg6Var2 = th6Var.a;
                xg6Var2.e = false;
                xg6Var2.f[0].requestFocus();
                while (true) {
                    zj2[] zj2VarArr2 = xg6Var2.f;
                    if (i >= zj2VarArr2.length) {
                        break;
                    } else {
                        zj2VarArr2[i].B(0.0f);
                        i++;
                    }
                }
        }
    }
}
