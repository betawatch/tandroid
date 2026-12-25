// default package

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class r3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c4a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ r3a(c4a c4aVar, boolean z, byte b) {
        this.a = b;
        this.b = c4aVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraDevice cameraDevice;
        a4a a4aVar;
        Surface surface;
        boolean z = false;
        switch (this.a) {
            case 0:
                c4a c4aVar = this.b;
                boolean z2 = this.c;
                if (c4aVar.P != z2) {
                    c4aVar.P = z2;
                    CameraCaptureSession cameraCaptureSession = c4aVar.A;
                    f4a f4aVar = c4aVar.j;
                    StringBuilder sb = new StringBuilder("standby torch requested: enabled=");
                    sb.append(z2);
                    sb.append(", available=");
                    a4a a4aVar2 = c4aVar.t0;
                    if (a4aVar2 != null && a4aVar2.b == y5a.b && c4a.D(a4aVar2.c)) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(", standbyId=");
                    CameraDevice cameraDevice2 = c4aVar.s0;
                    sb.append(cameraDevice2 != null ? cameraDevice2.getId() : null);
                    f4aVar.b(sb.toString());
                    if (c4aVar.n0 && cameraCaptureSession != null && (cameraDevice = c4aVar.s0) != null && (a4aVar = c4aVar.t0) != null && (surface = c4aVar.u) != null) {
                        try {
                            CaptureRequest.Builder v = c4aVar.v(cameraDevice, surface, a4aVar, false, false);
                            c4aVar.C = v;
                            cameraCaptureSession.setRepeatingRequest(v.build(), c4aVar.B1, c4aVar.n);
                            break;
                        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                            c4aVar.j.b("standby torch request failed: " + e.getMessage());
                            return;
                        }
                    }
                }
                break;
            default:
                c4a c4aVar2 = this.b;
                boolean z3 = this.c;
                c4aVar2.O = z3;
                c4aVar2.Q = c4aVar2.I();
                c4aVar2.R = 0;
                c4aVar2.S = 0;
                c4aVar2.j.b("torch requested: enabled=" + z3 + ", available=" + c4aVar2.I() + ", cameraId=" + c4aVar2.o + ", facing=" + c4aVar2.F);
                c4aVar2.a();
                break;
        }
    }
}
