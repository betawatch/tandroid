// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d5a b;
    public final /* synthetic */ y6a c;
    public final /* synthetic */ long d;

    public /* synthetic */ t4a(d5a d5aVar, y6a y6aVar, long j, byte b) {
        this.a = b;
        this.b = d5aVar;
        this.c = y6aVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                d5a d5aVar = this.b;
                d5aVar.c.post(new t4a(d5aVar, this.c, this.d, (byte) 1));
                break;
            default:
                d5a d5aVar2 = this.b;
                y6a y6aVar = this.c;
                long j = this.d;
                if (d5aVar2.V && d5aVar2.F == y6aVar) {
                    d5aVar2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + d5a.y(j));
                    f7a f7aVar = (f7a) d5aVar2.k.b;
                    Handler handler = f7aVar.i;
                    oo4 oo4Var = f7aVar.d;
                    Objects.requireNonNull(oo4Var);
                    handler.post(new v6a(oo4Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
