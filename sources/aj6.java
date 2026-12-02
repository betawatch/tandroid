// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj6 b;

    public /* synthetic */ aj6(cj6 cj6Var, byte b) {
        this.a = b;
        this.b = cj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        cj6 cj6Var = this.b;
        switch (b) {
            case 0:
                w69 w69Var = cj6Var.e;
                w69Var.getAnimatedDrawable().I(0, false, false);
                w69Var.d();
                ii6 ii6Var = cj6Var.a;
                if (ii6Var != null) {
                    ii6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                cj6Var.x = false;
                while (true) {
                    rl2[] rl2VarArr = cj6Var.a.f;
                    if (i >= rl2VarArr.length) {
                        break;
                    } else {
                        rl2VarArr[i].A(0.0f);
                        i++;
                    }
                }
            case 2:
                cj6Var.postDelayed(new aj6(cj6Var, (byte) 3), 150L);
                aj6 aj6Var = cj6Var.y;
                cj6Var.removeCallbacks(aj6Var);
                cj6Var.postDelayed(aj6Var, 3000L);
                cj6Var.x = true;
                break;
            default:
                ii6 ii6Var2 = cj6Var.a;
                ii6Var2.e = false;
                ii6Var2.f[0].requestFocus();
                while (true) {
                    rl2[] rl2VarArr2 = ii6Var2.f;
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
