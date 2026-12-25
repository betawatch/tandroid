// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class s3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c4a b;
    public final /* synthetic */ y5a c;
    public final /* synthetic */ long d;

    public /* synthetic */ s3a(c4a c4aVar, y5a y5aVar, long j, byte b) {
        this.a = b;
        this.b = c4aVar;
        this.c = y5aVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c4a c4aVar = this.b;
                c4aVar.c.post(new s3a(c4aVar, this.c, this.d, (byte) 1));
                break;
            default:
                c4a c4aVar2 = this.b;
                y5a y5aVar = this.c;
                long j = this.d;
                if (c4aVar2.V && c4aVar2.F == y5aVar) {
                    c4aVar2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + c4a.y(j));
                    f6a f6aVar = (f6a) c4aVar2.k.b;
                    Handler handler = f6aVar.i;
                    mo4 mo4Var = f6aVar.d;
                    Objects.requireNonNull(mo4Var);
                    handler.post(new v5a(mo4Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
