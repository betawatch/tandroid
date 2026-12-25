// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ft6 b;

    public /* synthetic */ dt6(ft6 ft6Var, byte b) {
        this.a = b;
        this.b = ft6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        ft6 ft6Var = this.b;
        switch (b) {
            case 0:
                yi9 yi9Var = ft6Var.e;
                yi9Var.getAnimatedDrawable().J(0, false, false);
                yi9Var.d();
                ks6 ks6Var = ft6Var.a;
                if (ks6Var != null) {
                    ks6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                ft6Var.x = false;
                while (true) {
                    cp2[] cp2VarArr = ft6Var.a.f;
                    if (i >= cp2VarArr.length) {
                        break;
                    } else {
                        cp2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                ft6Var.postDelayed(new dt6(ft6Var, (byte) 3), 150L);
                dt6 dt6Var = ft6Var.y;
                ft6Var.removeCallbacks(dt6Var);
                ft6Var.postDelayed(dt6Var, 3000L);
                ft6Var.x = true;
                break;
            default:
                ks6 ks6Var2 = ft6Var.a;
                ks6Var2.e = false;
                ks6Var2.f[0].requestFocus();
                while (true) {
                    cp2[] cp2VarArr2 = ks6Var2.f;
                    if (i >= cp2VarArr2.length) {
                        break;
                    } else {
                        cp2VarArr2[i].B(0.0f);
                        i++;
                    }
                }
        }
    }
}
