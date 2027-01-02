// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j43 b;

    public /* synthetic */ e43(j43 j43Var, byte b) {
        this.a = b;
        this.b = j43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j43 j43Var = this.b;
        switch (b) {
            case 0:
                j43Var.a.invalidate();
                break;
            default:
                ey9 ey9Var = j43Var.c;
                if (ey9Var.getParent() != null) {
                    if (j43Var.d) {
                        pm.F2(ey9Var);
                    } else {
                        try {
                            j43Var.b.removeView(ey9Var);
                        } catch (Exception unused) {
                        }
                    }
                    xs8 xs8Var = j43Var.q;
                    if (xs8Var != null) {
                        xs8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
