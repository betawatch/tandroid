// default package

import android.os.Handler;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class v3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c4a b;
    public final /* synthetic */ e4a c;

    public /* synthetic */ v3a(c4a c4aVar, e4a e4aVar, byte b) {
        this.a = b;
        this.b = c4aVar;
        this.c = e4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u4a u4aVar;
        byte b = 2;
        switch (this.a) {
            case 0:
                c4a c4aVar = this.b;
                e4a e4aVar = this.c;
                c4aVar.getClass();
                v3a v3aVar = new v3a(c4aVar, e4aVar, (byte) 3);
                Handler handler = c4aVar.n;
                if (handler != null) {
                    handler.post(v3aVar);
                    return;
                }
                return;
            case 1:
                c4a c4aVar2 = this.b;
                e4a e4aVar2 = this.c;
                c4aVar2.getClass();
                v3a v3aVar2 = new v3a(c4aVar2, e4aVar2, b);
                Handler handler2 = c4aVar2.n;
                if (handler2 != null) {
                    handler2.post(v3aVar2);
                    return;
                }
                return;
            case 2:
                c4a c4aVar3 = this.b;
                e4a e4aVar3 = this.c;
                if (c4aVar3.V && !c4aVar3.Z && c4aVar3.w == e4aVar3) {
                    c4aVar3.f();
                    if (c4aVar3.i0 == 0) {
                        c4aVar3.i0 = e4aVar3.f;
                    }
                    c4aVar3.j.b("common A/V start completed: segmentElapsedMs=" + c4a.y(c4aVar3.G0));
                    f6a f6aVar = (f6a) c4aVar3.k.b;
                    f6aVar.i.post(new q5a(f6aVar, b));
                    return;
                }
                return;
            default:
                c4a c4aVar4 = this.b;
                e4a e4aVar4 = this.c;
                if (!c4aVar4.V || c4aVar4.Z || c4aVar4.w != e4aVar4 || c4aVar4.z == null || (u4aVar = c4aVar4.v) == null) {
                    return;
                }
                try {
                    long j = e4aVar4.G;
                    if (j <= 0) {
                        throw new IllegalArgumentException("Invalid recording time origin");
                    }
                    u4aVar.z = j;
                    u4aVar.t0 = -1L;
                    u4aVar.u0 = 0L;
                    u4aVar.v0 = -1L;
                    u4aVar.A = Long.MAX_VALUE;
                    u4aVar.Y0 = true;
                    c4aVar4.j.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + c4a.y(c4aVar4.G0));
                    return;
                } catch (RuntimeException e) {
                    c4aVar4.f();
                    c4aVar4.R(e);
                    return;
                }
        }
    }
}
