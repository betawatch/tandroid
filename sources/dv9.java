// default package

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov9 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ dv9(ov9 ov9Var, boolean z, byte b) {
        this.a = b;
        this.b = ov9Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraDevice cameraDevice;
        mv9 mv9Var;
        Surface surface;
        boolean z = false;
        switch (this.a) {
            case 0:
                ov9 ov9Var = this.b;
                boolean z2 = this.c;
                if (ov9Var.P != z2) {
                    ov9Var.P = z2;
                    CameraCaptureSession cameraCaptureSession = ov9Var.A;
                    rv9 rv9Var = ov9Var.j;
                    StringBuilder sb = new StringBuilder("standby torch requested: enabled=");
                    sb.append(z2);
                    sb.append(", available=");
                    mv9 mv9Var2 = ov9Var.t0;
                    if (mv9Var2 != null && mv9Var2.b == ix9.b && ov9.D(mv9Var2.c)) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(", standbyId=");
                    CameraDevice cameraDevice2 = ov9Var.s0;
                    sb.append(cameraDevice2 != null ? cameraDevice2.getId() : null);
                    rv9Var.b(sb.toString());
                    if (ov9Var.n0 && cameraCaptureSession != null && (cameraDevice = ov9Var.s0) != null && (mv9Var = ov9Var.t0) != null && (surface = ov9Var.u) != null) {
                        try {
                            CaptureRequest.Builder v = ov9Var.v(cameraDevice, surface, mv9Var, false, false);
                            ov9Var.C = v;
                            cameraCaptureSession.setRepeatingRequest(v.build(), ov9Var.B1, ov9Var.n);
                            break;
                        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                            ov9Var.j.b("standby torch request failed: " + e.getMessage());
                            return;
                        }
                    }
                }
                break;
            default:
                ov9 ov9Var2 = this.b;
                boolean z3 = this.c;
                ov9Var2.O = z3;
                ov9Var2.Q = ov9Var2.I();
                ov9Var2.R = 0;
                ov9Var2.S = 0;
                ov9Var2.j.b("torch requested: enabled=" + z3 + ", available=" + ov9Var2.I() + ", cameraId=" + ov9Var2.o + ", facing=" + ov9Var2.F);
                ov9Var2.a();
                break;
        }
    }
}
