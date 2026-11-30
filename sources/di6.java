// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi6 b;

    public /* synthetic */ di6(fi6 fi6Var, byte b) {
        this.a = b;
        this.b = fi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        fi6 fi6Var = this.b;
        switch (b) {
            case 0:
                s59 s59Var = fi6Var.e;
                s59Var.getAnimatedDrawable().I(0, false, false);
                s59Var.d();
                lh6 lh6Var = fi6Var.a;
                if (lh6Var != null) {
                    lh6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                fi6Var.x = false;
                while (true) {
                    yk2[] yk2VarArr = fi6Var.a.f;
                    if (i >= yk2VarArr.length) {
                        break;
                    } else {
                        yk2VarArr[i].A(0.0f);
                        i++;
                    }
                }
            case 2:
                fi6Var.postDelayed(new di6(fi6Var, (byte) 3), 150L);
                di6 di6Var = fi6Var.y;
                fi6Var.removeCallbacks(di6Var);
                fi6Var.postDelayed(di6Var, 3000L);
                fi6Var.x = true;
                break;
            default:
                lh6 lh6Var2 = fi6Var.a;
                lh6Var2.e = false;
                lh6Var2.f[0].requestFocus();
                while (true) {
                    yk2[] yk2VarArr2 = lh6Var2.f;
                    if (i >= yk2VarArr2.length) {
                        break;
                    } else {
                        yk2VarArr2[i].A(0.0f);
                        i++;
                    }
                }
        }
    }
}
