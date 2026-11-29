// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh6 b;

    public /* synthetic */ uh6(wh6 wh6Var, byte b) {
        this.a = b;
        this.b = wh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        wh6 wh6Var = this.b;
        switch (b) {
            case 0:
                t49 t49Var = wh6Var.e;
                t49Var.getAnimatedDrawable().I(0, false, false);
                t49Var.d();
                bh6 bh6Var = wh6Var.a;
                if (bh6Var != null) {
                    bh6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                wh6Var.x = false;
                while (true) {
                    vl2[] vl2VarArr = wh6Var.a.f;
                    if (i >= vl2VarArr.length) {
                        break;
                    } else {
                        vl2VarArr[i].A(0.0f);
                        i++;
                    }
                }
            case 2:
                wh6Var.postDelayed(new uh6(wh6Var, (byte) 3), 150L);
                uh6 uh6Var = wh6Var.y;
                wh6Var.removeCallbacks(uh6Var);
                wh6Var.postDelayed(uh6Var, 3000L);
                wh6Var.x = true;
                break;
            default:
                bh6 bh6Var2 = wh6Var.a;
                bh6Var2.e = false;
                bh6Var2.f[0].requestFocus();
                while (true) {
                    vl2[] vl2VarArr2 = bh6Var2.f;
                    if (i >= vl2VarArr2.length) {
                        break;
                    } else {
                        vl2VarArr2[i].A(0.0f);
                        i++;
                    }
                }
        }
    }
}
