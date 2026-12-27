// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it6 b;

    public /* synthetic */ ht6(it6 it6Var, byte b) {
        this.a = b;
        this.b = it6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        it6 it6Var = this.b;
        switch (b) {
            case 0:
                jt6 jt6Var = it6Var.d;
                if (it6Var.b) {
                    boolean z = jt6Var.Q;
                    qj9 qj9Var = jt6Var.P;
                    bl1 bl1Var = jt6Var.n;
                    if (z && System.currentTimeMillis() - it6Var.a >= 10000) {
                        bl1Var.setAnimation(qj9Var);
                        qj9Var.J(0, false, false);
                        qj9Var.v0 = new ht6(it6Var, (byte) 1);
                        bl1Var.d();
                        it6Var.a = System.currentTimeMillis();
                    }
                    bl1Var.postDelayed(it6Var.c, 1000L);
                    break;
                }
                break;
            case 1:
                an.h3(new ht6(it6Var, (byte) 2));
                break;
            default:
                jt6 jt6Var2 = it6Var.d;
                qj9 qj9Var2 = jt6Var2.O;
                qj9Var2.J(0, false, false);
                jt6Var2.n.setAnimation(qj9Var2);
                break;
        }
    }
}
