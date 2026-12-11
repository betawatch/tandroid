// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ td2 b;
    public final /* synthetic */ RectF c;

    public /* synthetic */ cv1(td2 td2Var, RectF rectF, byte b) {
        this.a = b;
        this.b = td2Var;
        this.c = rectF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        RectF rectF = this.c;
        td2 td2Var = this.b;
        switch (b) {
            case 0:
                am.g3(new cv1(td2Var, rectF, (byte) 1), 400L);
                break;
            default:
                if (td2Var.getScrimBlockBounds() == rectF) {
                    td2Var.setScrimBlockBounds(null);
                    break;
                }
                break;
        }
    }
}
