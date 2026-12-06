// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ bv1(qd2 qd2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = qd2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        qd2 qd2Var = this.b;
        switch (b) {
            case 0:
                ul.f3(new bv1(qd2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (qd2Var.getScrimBlockBounds() == rectF) {
                    qd2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
