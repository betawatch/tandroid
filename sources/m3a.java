// default package

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ m3a(x3a x3aVar, boolean z, byte b) {
        this.a = b;
        this.b = x3aVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraDevice cameraDevice;
        v3a v3aVar;
        Surface surface;
        boolean z = false;
        switch (this.a) {
            case 0:
                x3a x3aVar = this.b;
                boolean z2 = this.c;
                if (x3aVar.P != z2) {
                    x3aVar.P = z2;
                    CameraCaptureSession cameraCaptureSession = x3aVar.A;
                    a4a a4aVar = x3aVar.j;
                    StringBuilder sb = new StringBuilder("standby torch requested: enabled=");
                    sb.append(z2);
                    sb.append(", available=");
                    v3a v3aVar2 = x3aVar.t0;
                    if (v3aVar2 != null && v3aVar2.b == r5a.b && x3a.D(v3aVar2.c)) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(", standbyId=");
                    CameraDevice cameraDevice2 = x3aVar.s0;
                    sb.append(cameraDevice2 != null ? cameraDevice2.getId() : null);
                    a4aVar.b(sb.toString());
                    if (x3aVar.n0 && cameraCaptureSession != null && (cameraDevice = x3aVar.s0) != null && (v3aVar = x3aVar.t0) != null && (surface = x3aVar.u) != null) {
                        try {
                            CaptureRequest.Builder v = x3aVar.v(cameraDevice, surface, v3aVar, false, false);
                            x3aVar.C = v;
                            cameraCaptureSession.setRepeatingRequest(v.build(), x3aVar.B1, x3aVar.n);
                            break;
                        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                            x3aVar.j.b("standby torch request failed: " + e.getMessage());
                            return;
                        }
                    }
                }
                break;
            default:
                x3a x3aVar2 = this.b;
                boolean z3 = this.c;
                x3aVar2.O = z3;
                x3aVar2.Q = x3aVar2.I();
                x3aVar2.R = 0;
                x3aVar2.S = 0;
                x3aVar2.j.b("torch requested: enabled=" + z3 + ", available=" + x3aVar2.I() + ", cameraId=" + x3aVar2.o + ", facing=" + x3aVar2.F);
                x3aVar2.a();
                break;
        }
    }
}
