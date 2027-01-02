// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn9 b;

    public /* synthetic */ qm9(cn9 cn9Var, byte b) {
        this.a = b;
        this.b = cn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rn9 rn9Var;
        byte b = this.a;
        cn9 cn9Var = this.b;
        switch (b) {
            case 0:
                cn9Var.V = false;
                cn9Var.f();
                en9 en9Var = cn9Var.w;
                if (en9Var != null) {
                    long r = en9Var.r();
                    rn9 rn9Var2 = cn9Var.v;
                    if (rn9Var2 != null && r != Long.MAX_VALUE) {
                        rn9Var2.A = Math.max(0L, r) * 1000;
                        Handler handler = rn9Var2.E;
                        if (handler != null) {
                            handler.removeCallbacks(rn9Var2.d1);
                        }
                    }
                }
                ArrayList P = cn9Var.P();
                en9 en9Var2 = cn9Var.w;
                if (en9Var2 != null) {
                    en9Var2.w();
                    cn9Var.w = null;
                }
                cn9Var.Z = false;
                bp9 bp9Var = (bp9) cn9Var.k.b;
                bp9Var.i.post(new mo9(bp9Var, (byte) 3));
                cn9Var.m(P);
                break;
            case 1:
                cn9Var.K();
                break;
            case 2:
                cn9Var.r();
                break;
            case 3:
                int x = cn9Var.x();
                if (x != cn9Var.F0 && (rn9Var = cn9Var.v) != null) {
                    cn9Var.F0 = x;
                    rn9Var.X0 = x;
                    Handler handler2 = rn9Var.E;
                    if (rn9Var.W0 && handler2 != null) {
                        handler2.post(new ff7((Object) rn9Var, x, (byte) 19));
                    }
                    cn9Var.j.b("display rotation applied: degrees=" + x);
                    break;
                }
                break;
            case 4:
                cn9Var.f0();
                break;
            case 5:
                cn9Var.e0 = true;
                Handler handler3 = cn9Var.n;
                if (handler3 != null) {
                    handler3.post(new qm9(cn9Var, (byte) 6));
                    break;
                }
                break;
            case 6:
                cn9Var.Z();
                break;
            case 7:
                en9 en9Var3 = cn9Var.x;
                if (cn9Var.V && !cn9Var.Z && en9Var3 != null && cn9Var.w == en9Var3) {
                    cn9Var.x = null;
                    cn9Var.R(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    break;
                }
                break;
            case 8:
                if (cn9Var.V && !cn9Var.Z && !cn9Var.e0 && cn9Var.z != null) {
                    cn9Var.j.b("active camera first frame timeout: dualActive=" + cn9Var.n0 + ", captureFrames=" + cn9Var.b1 + ", retried=" + cn9Var.f0 + ", segmentElapsedMs=" + cn9.y(cn9Var.G0));
                    if (!cn9Var.f0) {
                        cn9Var.f0 = true;
                        if (!cn9Var.n0) {
                            cn9Var.j("active camera delivered no frames", null);
                            break;
                        } else {
                            cn9Var.z("active camera delivered no frames", null, false);
                            break;
                        }
                    } else {
                        cn9Var.R(new IllegalStateException("The camera delivered no frames"));
                        break;
                    }
                }
                break;
            default:
                if (cn9Var.n0 && cn9Var.M > 0.0f) {
                    if (cn9Var.V && !cn9Var.W && cn9Var.z != null && cn9Var.p0) {
                        cn9Var.o0 = true;
                        cn9Var.w("zoom requested", null, 5);
                        break;
                    }
                } else {
                    cn9Var.a();
                    break;
                }
                break;
        }
    }
}
