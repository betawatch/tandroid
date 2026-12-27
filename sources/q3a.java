// default package

import android.os.Handler;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3a b;
    public final /* synthetic */ z3a c;

    public /* synthetic */ q3a(x3a x3aVar, z3a z3aVar, byte b) {
        this.a = b;
        this.b = x3aVar;
        this.c = z3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n4a n4aVar;
        byte b = 2;
        switch (this.a) {
            case 0:
                x3a x3aVar = this.b;
                z3a z3aVar = this.c;
                x3aVar.getClass();
                q3a q3aVar = new q3a(x3aVar, z3aVar, (byte) 3);
                Handler handler = x3aVar.n;
                if (handler != null) {
                    handler.post(q3aVar);
                    return;
                }
                return;
            case 1:
                x3a x3aVar2 = this.b;
                z3a z3aVar2 = this.c;
                x3aVar2.getClass();
                q3a q3aVar2 = new q3a(x3aVar2, z3aVar2, b);
                Handler handler2 = x3aVar2.n;
                if (handler2 != null) {
                    handler2.post(q3aVar2);
                    return;
                }
                return;
            case 2:
                x3a x3aVar3 = this.b;
                z3a z3aVar3 = this.c;
                if (x3aVar3.V && !x3aVar3.Z && x3aVar3.w == z3aVar3) {
                    x3aVar3.f();
                    if (x3aVar3.i0 == 0) {
                        x3aVar3.i0 = z3aVar3.f;
                    }
                    x3aVar3.j.b("common A/V start completed: segmentElapsedMs=" + x3a.y(x3aVar3.G0));
                    y5a y5aVar = (y5a) x3aVar3.k.b;
                    y5aVar.i.post(new j5a(y5aVar, b));
                    return;
                }
                return;
            default:
                x3a x3aVar4 = this.b;
                z3a z3aVar4 = this.c;
                if (!x3aVar4.V || x3aVar4.Z || x3aVar4.w != z3aVar4 || x3aVar4.z == null || (n4aVar = x3aVar4.v) == null) {
                    return;
                }
                try {
                    long j = z3aVar4.G;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    n4aVar.z = j;
                    n4aVar.t0 = -1L;
                    n4aVar.u0 = 0L;
                    n4aVar.v0 = -1L;
                    n4aVar.A = Long.MAX_VALUE;
                    n4aVar.Y0 = true;
                    x3aVar4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + x3a.y(x3aVar4.G0));
                    return;
                } catch (RuntimeException e) {
                    x3aVar4.f();
                    x3aVar4.R(e);
                    return;
                }
        }
    }
}
