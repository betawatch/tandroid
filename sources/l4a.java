// default package

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w4a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ l4a(w4a w4aVar, boolean z, byte b) {
        this.a = b;
        this.b = w4aVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraDevice cameraDevice;
        u4a u4aVar;
        Surface surface;
        boolean z = false;
        switch (this.a) {
            case 0:
                w4a w4aVar = this.b;
                boolean z2 = this.c;
                if (w4aVar.P != z2) {
                    w4aVar.P = z2;
                    CameraCaptureSession cameraCaptureSession = w4aVar.A;
                    z4a z4aVar = w4aVar.j;
                    StringBuilder sb = new StringBuilder("standby torch requested: enabled=");
                    sb.append(z2);
                    sb.append(", available=");
                    u4a u4aVar2 = w4aVar.t0;
                    if (u4aVar2 != null && u4aVar2.b == r6a.b && w4a.D(u4aVar2.c)) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(", standbyId=");
                    CameraDevice cameraDevice2 = w4aVar.s0;
                    sb.append(cameraDevice2 != null ? cameraDevice2.getId() : null);
                    z4aVar.b(sb.toString());
                    if (w4aVar.n0 && cameraCaptureSession != null && (cameraDevice = w4aVar.s0) != null && (u4aVar = w4aVar.t0) != null && (surface = w4aVar.u) != null) {
                        try {
                            CaptureRequest.Builder v = w4aVar.v(cameraDevice, surface, u4aVar, false, false);
                            w4aVar.C = v;
                            cameraCaptureSession.setRepeatingRequest(v.build(), w4aVar.B1, w4aVar.n);
                            break;
                        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                            w4aVar.j.b("standby torch request failed: " + e.getMessage());
                            return;
                        }
                    }
                }
                break;
            default:
                w4a w4aVar2 = this.b;
                boolean z3 = this.c;
                w4aVar2.O = z3;
                w4aVar2.Q = w4aVar2.I();
                w4aVar2.R = 0;
                w4aVar2.S = 0;
                w4aVar2.j.b("torch requested: enabled=" + z3 + ", available=" + w4aVar2.I() + ", cameraId=" + w4aVar2.o + ", facing=" + w4aVar2.F);
                w4aVar2.a();
                break;
        }
    }
}
