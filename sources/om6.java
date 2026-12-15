// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm6 b;

    public /* synthetic */ om6(rm6 rm6Var, byte b) {
        this.a = b;
        this.b = rm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        rm6 rm6Var = this.b;
        switch (b) {
            case 0:
                hb9 hb9Var = rm6Var.e;
                hb9Var.getAnimatedDrawable().J(0, false, false);
                hb9Var.d();
                wl6 wl6Var = rm6Var.a;
                if (wl6Var != null) {
                    wl6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                rm6Var.x = false;
                while (true) {
                    zm2[] zm2VarArr = rm6Var.a.f;
                    if (i >= zm2VarArr.length) {
                        break;
                    } else {
                        zm2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                rm6Var.postDelayed(new om6(rm6Var, (byte) 3), 150L);
                om6 om6Var = rm6Var.y;
                rm6Var.removeCallbacks(om6Var);
                rm6Var.postDelayed(om6Var, 3000L);
                rm6Var.x = true;
                break;
            default:
                wl6 wl6Var2 = rm6Var.a;
                wl6Var2.e = false;
                wl6Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr2 = wl6Var2.f;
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
