// default package

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class b4a extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ c4a f;

    public b4a(c4a c4aVar, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = c4aVar;
        this.a = stateCallback;
        this.b = z;
        c4aVar.A0++;
    }

    public final void a() {
        boolean z = this.b;
        c4a c4aVar = this.f;
        if (z) {
            if (c4aVar.z0 == this) {
                c4aVar.z0 = null;
            }
        } else if (c4aVar.y0 == this) {
            c4aVar.y0 = null;
        }
    }

    public final boolean b() {
        if (this.f.x0) {
            return false;
        }
        boolean z = this.b;
        c4a c4aVar = this.f;
        return (z ? c4aVar.z0 : c4aVar.y0) == this;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        c4a c4aVar = this.f;
        int i = c4aVar.A0 - 1;
        c4aVar.A0 = i;
        HandlerThread handlerThread = c4aVar.B0;
        if (i > 0 || handlerThread == null) {
            return;
        }
        c4aVar.B0 = null;
        c4aVar.j.b("camera open results settled after release; quitting thread");
        handlerThread.quitSafely();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        if (!this.e || this.f.x0) {
            return;
        }
        this.a.onClosed(cameraDevice);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean b = b();
        c();
        if (this.f.x0 || !(this.d || b)) {
            cameraDevice.close();
            return;
        }
        a();
        this.e = true;
        this.a.onDisconnected(cameraDevice);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        boolean b = b();
        c();
        if (!this.f.x0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onError(cameraDevice, i);
            return;
        }
        this.f.j.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + c4a.e(i) + ", warm=" + this.b);
        cameraDevice.close();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        boolean b = b();
        a();
        c();
        if (b) {
            this.d = true;
            this.e = true;
            this.f.v0.add(cameraDevice);
            this.a.onOpened(cameraDevice);
            return;
        }
        this.f.j.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.x0);
        cameraDevice.close();
    }
}
