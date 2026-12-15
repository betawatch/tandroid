// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om6 b;

    public /* synthetic */ lm6(om6 om6Var, byte b) {
        this.a = b;
        this.b = om6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        om6 om6Var = this.b;
        switch (b) {
            case 0:
                db9 db9Var = om6Var.e;
                db9Var.getAnimatedDrawable().J(0, false, false);
                db9Var.d();
                tl6 tl6Var = om6Var.a;
                if (tl6Var != null) {
                    tl6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                om6Var.x = false;
                while (true) {
                    zm2[] zm2VarArr = om6Var.a.f;
                    if (i >= zm2VarArr.length) {
                        break;
                    } else {
                        zm2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                om6Var.postDelayed(new lm6(om6Var, (byte) 3), 150L);
                lm6 lm6Var = om6Var.y;
                om6Var.removeCallbacks(lm6Var);
                om6Var.postDelayed(lm6Var, 3000L);
                om6Var.x = true;
                break;
            default:
                tl6 tl6Var2 = om6Var.a;
                tl6Var2.e = false;
                tl6Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr2 = tl6Var2.f;
                    if (i >= zm2VarArr2.length) {
                        break;
                    } else {
                        zm2VarArr2[i].B(0.0f);
                        i++;
                    }
                }
        }
    }
}
