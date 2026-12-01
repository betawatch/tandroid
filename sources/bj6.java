// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj6 b;

    public /* synthetic */ bj6(dj6 dj6Var, byte b) {
        this.a = b;
        this.b = dj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                u69 u69Var = dj6Var.e;
                u69Var.getAnimatedDrawable().I(0, false, false);
                u69Var.d();
                ji6 ji6Var = dj6Var.a;
                if (ji6Var != null) {
                    ji6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                dj6Var.x = false;
                while (true) {
                    rl2[] rl2VarArr = dj6Var.a.f;
                    if (i >= rl2VarArr.length) {
                        break;
                    } else {
                        rl2VarArr[i].A(0.0f);
                        i++;
                    }
                }
            case 2:
                dj6Var.postDelayed(new bj6(dj6Var, (byte) 3), 150L);
                bj6 bj6Var = dj6Var.y;
                dj6Var.removeCallbacks(bj6Var);
                dj6Var.postDelayed(bj6Var, 3000L);
                dj6Var.x = true;
                break;
            default:
                ji6 ji6Var2 = dj6Var.a;
                ji6Var2.e = false;
                ji6Var2.f[0].requestFocus();
                while (true) {
                    rl2[] rl2VarArr2 = ji6Var2.f;
                    if (i >= rl2VarArr2.length) {
                        break;
                    } else {
                        rl2VarArr2[i].A(0.0f);
                        i++;
                    }
                }
        }
    }
}
