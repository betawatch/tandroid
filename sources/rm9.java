// default package

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class rm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn9 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ rm9(cn9 cn9Var, boolean z, byte b) {
        this.a = b;
        this.b = cn9Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraDevice cameraDevice;
        an9 an9Var;
        Surface surface;
        boolean z = false;
        switch (this.a) {
            case 0:
                cn9 cn9Var = this.b;
                boolean z2 = this.c;
                if (cn9Var.P != z2) {
                    cn9Var.P = z2;
                    CameraCaptureSession cameraCaptureSession = cn9Var.A;
                    fn9 fn9Var = cn9Var.j;
                    StringBuilder sb = new StringBuilder("standby torch requested: enabled=");
                    sb.append(z2);
                    sb.append(", available=");
                    an9 an9Var2 = cn9Var.t0;
                    if (an9Var2 != null && an9Var2.b == vo9.b && cn9.D(an9Var2.c)) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(", standbyId=");
                    CameraDevice cameraDevice2 = cn9Var.s0;
                    sb.append(cameraDevice2 != null ? cameraDevice2.getId() : null);
                    fn9Var.b(sb.toString());
                    if (cn9Var.n0 && cameraCaptureSession != null && (cameraDevice = cn9Var.s0) != null && (an9Var = cn9Var.t0) != null && (surface = cn9Var.u) != null) {
                        try {
                            CaptureRequest.Builder v = cn9Var.v(cameraDevice, surface, an9Var, false, false);
                            cn9Var.C = v;
                            cameraCaptureSession.setRepeatingRequest(v.build(), cn9Var.B1, cn9Var.n);
                            break;
                        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                            cn9Var.j.b("standby torch request failed: " + e.getMessage());
                            return;
                        }
                    }
                }
                break;
            default:
                cn9 cn9Var2 = this.b;
                boolean z3 = this.c;
                cn9Var2.O = z3;
                cn9Var2.Q = cn9Var2.I();
                cn9Var2.R = 0;
                cn9Var2.S = 0;
                cn9Var2.j.b("torch requested: enabled=" + z3 + ", available=" + cn9Var2.I() + ", cameraId=" + cn9Var2.o + ", facing=" + cn9Var2.F);
                cn9Var2.a();
                break;
        }
    }
}
