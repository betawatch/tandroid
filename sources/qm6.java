// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm6 b;

    public /* synthetic */ qm6(tm6 tm6Var, byte b) {
        this.a = b;
        this.b = tm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        tm6 tm6Var = this.b;
        switch (b) {
            case 0:
                jb9 jb9Var = tm6Var.e;
                jb9Var.getAnimatedDrawable().J(0, false, false);
                jb9Var.d();
                yl6 yl6Var = tm6Var.a;
                if (yl6Var != null) {
                    yl6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                tm6Var.x = false;
                while (true) {
                    zm2[] zm2VarArr = tm6Var.a.f;
                    if (i >= zm2VarArr.length) {
                        break;
                    } else {
                        zm2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                tm6Var.postDelayed(new qm6(tm6Var, (byte) 3), 150L);
                qm6 qm6Var = tm6Var.y;
                tm6Var.removeCallbacks(qm6Var);
                tm6Var.postDelayed(qm6Var, 3000L);
                tm6Var.x = true;
                break;
            default:
                yl6 yl6Var2 = tm6Var.a;
                yl6Var2.e = false;
                yl6Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr2 = yl6Var2.f;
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
