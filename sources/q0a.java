// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v0a b;

    public /* synthetic */ q0a(v0a v0aVar, byte b) {
        this.a = b;
        this.b = v0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v0a v0aVar = this.b;
        switch (b) {
            case 0:
                q0a q0aVar = v0aVar.a0;
                if (v0aVar.x != null) {
                    v0aVar.b0 = r1.S() / v0aVar.x.U();
                    u0a u0aVar = v0aVar.O;
                    if (u0aVar != null) {
                        u0aVar.Cc = (v0aVar.x.U() - v0aVar.x.S()) / 1000;
                        v0aVar.O.W3();
                        i1a seekBarWaveform = v0aVar.O.getSeekBarWaveform();
                        if (seekBarWaveform != null) {
                            float f = v0aVar.b0;
                            seekBarWaveform.J = true;
                            seekBarWaveform.K = f;
                            ec2 ec2Var = seekBarWaveform.n;
                            if (ec2Var != null) {
                                ec2Var.invalidate();
                            }
                        }
                    }
                    if (v0aVar.x.c0()) {
                        gl.r(q0aVar);
                        gl.e3(q0aVar, 16L);
                        break;
                    }
                }
                break;
            case 1:
                v0aVar.c();
                break;
            case 2:
                v0aVar.b();
                break;
            default:
                if (v0aVar.d == null) {
                    gl.d3(new q0a(v0aVar, (byte) 2));
                    ec2 ec2Var2 = v0aVar.P;
                    if (ec2Var2 != null) {
                        ec2Var2.setVisibility(0);
                        v0aVar.P.invalidate();
                    }
                }
                MediaController.z().K0();
                break;
        }
    }
}
