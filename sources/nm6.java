// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm6 b;

    public /* synthetic */ nm6(qm6 qm6Var, byte b) {
        this.a = b;
        this.b = qm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        qm6 qm6Var = this.b;
        switch (b) {
            case 0:
                gb9 gb9Var = qm6Var.e;
                gb9Var.getAnimatedDrawable().J(0, false, false);
                gb9Var.d();
                vl6 vl6Var = qm6Var.a;
                if (vl6Var != null) {
                    vl6Var.f[0].requestFocus();
                    break;
                }
                break;
            case 1:
                qm6Var.x = false;
                while (true) {
                    zm2[] zm2VarArr = qm6Var.a.f;
                    if (i >= zm2VarArr.length) {
                        break;
                    } else {
                        zm2VarArr[i].B(0.0f);
                        i++;
                    }
                }
            case 2:
                qm6Var.postDelayed(new nm6(qm6Var, (byte) 3), 150L);
                nm6 nm6Var = qm6Var.y;
                qm6Var.removeCallbacks(nm6Var);
                qm6Var.postDelayed(nm6Var, 3000L);
                qm6Var.x = true;
                break;
            default:
                vl6 vl6Var2 = qm6Var.a;
                vl6Var2.e = false;
                vl6Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr2 = vl6Var2.f;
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
