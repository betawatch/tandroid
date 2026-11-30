// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp9 b;
    public final /* synthetic */ mr9 c;
    public final /* synthetic */ long d;

    public /* synthetic */ pp9(yp9 yp9Var, mr9 mr9Var, long j, byte b) {
        this.a = b;
        this.b = yp9Var;
        this.c = mr9Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yp9 yp9Var = this.b;
                yp9Var.c.post(new pp9(yp9Var, this.c, this.d, (byte) 1));
                break;
            default:
                yp9 yp9Var2 = this.b;
                mr9 mr9Var = this.c;
                long j = this.d;
                if (yp9Var2.U && yp9Var2.F == mr9Var) {
                    yp9Var2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + yp9.x(j));
                    tr9 tr9Var = (tr9) yp9Var2.k.b;
                    Handler handler = tr9Var.i;
                    hk4 hk4Var = tr9Var.d;
                    Objects.requireNonNull(hk4Var);
                    handler.post(new d89(hk4Var, (byte) 18));
                    break;
                }
                break;
        }
    }
}
