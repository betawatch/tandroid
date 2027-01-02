// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ mt1(nb2 nb2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = nb2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        nb2 nb2Var = this.b;
        switch (b) {
            case 0:
                pm.i3(new mt1(nb2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (nb2Var.getScrimBlockBounds() == rectF) {
                    nb2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
