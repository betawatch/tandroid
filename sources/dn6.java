// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gn6 b;

    public /* synthetic */ dn6(gn6 gn6Var, byte b) {
        this.a = b;
        this.b = gn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        gn6 gn6Var = this.b;
        switch (b) {
            case 0:
                fd9 fd9Var = gn6Var.e;
                fd9Var.getAnimatedDrawable().J(0, false, false);
                fd9Var.d();
                lm6 lm6Var = gn6Var.a;
                if (lm6Var != null) {
                    lm6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                gn6Var.x = false;
                while (true) {
                    ym2[] ym2VarArr = gn6Var.a.f;
                    if (i >= ym2VarArr.length) {
                        break;
                    } else {
                        ym2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                gn6Var.postDelayed(new dn6(gn6Var, (byte) 3), 150L);
                dn6 dn6Var = gn6Var.y;
                gn6Var.removeCallbacks(dn6Var);
                gn6Var.postDelayed(dn6Var, 3000L);
                gn6Var.x = true;
                break;
            default:
                lm6 lm6Var2 = gn6Var.a;
                lm6Var2.e = false;
                lm6Var2.f[0].requestFocus();
                while (true) {
                    ym2[] ym2VarArr2 = lm6Var2.f;
                    if (i >= ym2VarArr2.length) {
                        break;
                    } else {
                        ym2VarArr2[i].B(0.0f);
                        i++;
                    }
                }
        }
    }
}
