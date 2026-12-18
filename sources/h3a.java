// default package

import android.os.Handler;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o3a b;
    public final /* synthetic */ q3a c;

    public /* synthetic */ h3a(o3a o3aVar, q3a q3aVar, byte b) {
        this.a = b;
        this.b = o3aVar;
        this.c = q3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g4a g4aVar;
        byte b = 2;
        switch (this.a) {
            case 0:
                o3a o3aVar = this.b;
                q3a q3aVar = this.c;
                o3aVar.getClass();
                h3a h3aVar = new h3a(o3aVar, q3aVar, (byte) 3);
                Handler handler = o3aVar.n;
                if (handler != null) {
                    handler.post(h3aVar);
                    return;
                }
                return;
            case 1:
                o3a o3aVar2 = this.b;
                q3a q3aVar2 = this.c;
                o3aVar2.getClass();
                h3a h3aVar2 = new h3a(o3aVar2, q3aVar2, b);
                Handler handler2 = o3aVar2.n;
                if (handler2 != null) {
                    handler2.post(h3aVar2);
                    return;
                }
                return;
            case 2:
                o3a o3aVar3 = this.b;
                q3a q3aVar3 = this.c;
                if (o3aVar3.V && !o3aVar3.Z && o3aVar3.w == q3aVar3) {
                    o3aVar3.f();
                    if (o3aVar3.i0 == 0) {
                        o3aVar3.i0 = q3aVar3.e;
                    }
                    o3aVar3.j.b("common A/V start completed: segmentElapsedMs=" + o3a.y(o3aVar3.F0));
                    r5a r5aVar = (r5a) o3aVar3.k.b;
                    r5aVar.i.post(new c5a(r5aVar, b));
                    return;
                }
                return;
            default:
                o3a o3aVar4 = this.b;
                q3a q3aVar4 = this.c;
                if (!o3aVar4.V || o3aVar4.Z || o3aVar4.w != q3aVar4 || o3aVar4.z == null || (g4aVar = o3aVar4.v) == null) {
                    return;
                }
                try {
                    long j = q3aVar4.F;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    g4aVar.z = j;
                    g4aVar.t0 = -1L;
                    g4aVar.u0 = 0L;
                    g4aVar.v0 = -1L;
                    g4aVar.A = Long.MAX_VALUE;
                    g4aVar.Y0 = true;
                    o3aVar4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + o3a.y(o3aVar4.F0));
                    return;
                } catch (RuntimeException e) {
                    o3aVar4.f();
                    o3aVar4.P(e);
                    return;
                }
        }
    }
}
