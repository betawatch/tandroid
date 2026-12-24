// default package

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d5a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ s4a(d5a d5aVar, boolean z, byte b) {
        this.a = b;
        this.b = d5aVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraDevice cameraDevice;
        b5a b5aVar;
        Surface surface;
        byte b = this.a;
        boolean z = false;
        boolean z2 = this.c;
        switch (b) {
            case 0:
                d5a d5aVar = this.b;
                g5a g5aVar = d5aVar.j;
                if (d5aVar.P != z2) {
                    d5aVar.P = z2;
                    CameraCaptureSession cameraCaptureSession = d5aVar.A;
                    StringBuilder sb = new StringBuilder("standby torch requested: enabled=");
                    sb.append(z2);
                    sb.append(", available=");
                    b5a b5aVar2 = d5aVar.s0;
                    if (b5aVar2 != null && b5aVar2.b == y6a.b && d5a.D(b5aVar2.c)) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(", standbyId=");
                    CameraDevice cameraDevice2 = d5aVar.r0;
                    sb.append(cameraDevice2 != null ? cameraDevice2.getId() : null);
                    g5aVar.b(sb.toString());
                    if (d5aVar.n0 && cameraCaptureSession != null && (cameraDevice = d5aVar.r0) != null && (b5aVar = d5aVar.s0) != null && (surface = d5aVar.u) != null) {
                        try {
                            CaptureRequest.Builder v = d5aVar.v(cameraDevice, surface, b5aVar, false, false);
                            d5aVar.C = v;
                            cameraCaptureSession.setRepeatingRequest(v.build(), d5aVar.A1, d5aVar.n);
                            break;
                        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                            g5aVar.b("standby torch request failed: " + e.getMessage());
                            return;
                        }
                    }
                }
                break;
            default:
                d5a d5aVar2 = this.b;
                d5aVar2.O = z2;
                d5aVar2.Q = d5aVar2.G();
                d5aVar2.R = 0;
                d5aVar2.S = 0;
                d5aVar2.j.b("torch requested: enabled=" + z2 + ", available=" + d5aVar2.G() + ", cameraId=" + d5aVar2.o + ", facing=" + d5aVar2.F);
                d5aVar2.a();
                break;
        }
    }
}
