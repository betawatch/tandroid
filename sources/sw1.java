// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eg2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ sw1(eg2 eg2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = eg2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        eg2 eg2Var = this.b;
        switch (b) {
            case 0:
                cn.h3(new sw1(eg2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (eg2Var.getScrimBlockBounds() == rectF) {
                    eg2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
