// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class m1g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u1g b;

    public /* synthetic */ m1g(u1g u1gVar, byte b) {
        this.a = b;
        this.b = u1gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k1g j;
        byte b = this.a;
        u1g u1gVar = this.b;
        switch (b) {
            case 0:
                u1gVar.w0 = false;
                u1gVar.k0 = null;
                u1gVar.h0();
                break;
            case 1:
                u1gVar.R();
                break;
            case 2:
                t1g t1gVar = u1gVar.k0;
                if (t1gVar != null && !u1gVar.q0) {
                    if (!u1gVar.y0) {
                        if (u1gVar.t0 && (j = u1gVar.j(t1gVar)) != null) {
                            u1gVar.T(j);
                            break;
                        }
                    } else {
                        u1gVar.r0 = true;
                        u1gVar.l0 = t1gVar;
                        u1gVar.F0 = Float.NaN;
                        u1gVar.I0 = Float.NaN;
                        u1gVar.G0 = 0.0f;
                        u1gVar.P0 = false;
                        u1gVar.H0 = t1gVar.i.b;
                        t1gVar.q.a(0.0f);
                        t1g t1gVar2 = u1gVar.k0;
                        s1g s1gVar = t1gVar2.l;
                        s1gVar.d = 260.0f;
                        s1gVar.e = 0.58f;
                        s1gVar.b = 1.0f;
                        long j2 = u1gVar.R0 + 1;
                        u1gVar.R0 = j2;
                        t1gVar2.I = j2;
                        vm vmVar = t1gVar2.c;
                        vmVar.y0 = true;
                        vmVar.u0(false);
                        u1gVar.performHapticFeedback(0);
                        u1gVar.h0();
                        break;
                    }
                }
                break;
            default:
                if (u1gVar.u0 && u1gVar.k0 != null) {
                    u1gVar.u0 = false;
                    u1gVar.t0 = true;
                    u1gVar.removeCallbacks(u1gVar.F1);
                    ((ozf) u1gVar.d.b).Q();
                    u1gVar.getParent().requestDisallowInterceptTouchEvent(true);
                    u1gVar.performHapticFeedback(4);
                    k1g j3 = u1gVar.j(u1gVar.k0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    u1gVar.h0();
                    break;
                }
                break;
        }
    }
}
