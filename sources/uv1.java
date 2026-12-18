// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ uv1(bf2 bf2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = bf2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        bf2 bf2Var = this.b;
        switch (b) {
            case 0:
                cm.g3(new uv1(bf2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (bf2Var.getScrimBlockBounds() == rectF) {
                    bf2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
