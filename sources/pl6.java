// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl6 b;

    public /* synthetic */ pl6(sl6 sl6Var, byte b) {
        this.a = b;
        this.b = sl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        sl6 sl6Var = this.b;
        switch (b) {
            case 0:
                ca9 ca9Var = sl6Var.e;
                ca9Var.getAnimatedDrawable().J(0, false, false);
                ca9Var.d();
                xk6 xk6Var = sl6Var.a;
                if (xk6Var != null) {
                    xk6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                sl6Var.x = false;
                while (true) {
                    nm2[] nm2VarArr = sl6Var.a.f;
                    if (i >= nm2VarArr.length) {
                        break;
                    } else {
                        nm2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                sl6Var.postDelayed(new pl6(sl6Var, (byte) 3), 150L);
                pl6 pl6Var = sl6Var.y;
                sl6Var.removeCallbacks(pl6Var);
                sl6Var.postDelayed(pl6Var, 3000L);
                sl6Var.x = true;
                break;
            default:
                xk6 xk6Var2 = sl6Var.a;
                xk6Var2.e = false;
                xk6Var2.f[0].requestFocus();
                while (true) {
                    nm2[] nm2VarArr2 = xk6Var2.f;
                    if (i >= nm2VarArr2.length) {
                        break;
                    } else {
                        nm2VarArr2[i].B(0.0f);
                        i++;
                    }
                }
        }
    }
}
