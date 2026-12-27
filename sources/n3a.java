// default package

import android.os.Handler;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3a b;
    public final /* synthetic */ r5a c;
    public final /* synthetic */ long d;

    public /* synthetic */ n3a(x3a x3aVar, r5a r5aVar, long j, byte b) {
        this.a = b;
        this.b = x3aVar;
        this.c = r5aVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                x3a x3aVar = this.b;
                x3aVar.c.post(new n3a(x3aVar, this.c, this.d, (byte) 1));
                break;
            default:
                x3a x3aVar2 = this.b;
                r5a r5aVar = this.c;
                long j = this.d;
                if (x3aVar2.V && x3aVar2.F == r5aVar) {
                    x3aVar2.j.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + x3a.y(j));
                    y5a y5aVar = (y5a) x3aVar2.k.b;
                    Handler handler = y5aVar.i;
                    gk3 gk3Var = y5aVar.d;
                    Objects.requireNonNull(gk3Var);
                    handler.post(new o5a(gk3Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
