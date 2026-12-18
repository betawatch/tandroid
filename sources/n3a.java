// default package

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class n3a extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ o3a f;

    public n3a(o3a o3aVar, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = o3aVar;
        this.a = stateCallback;
        this.b = z;
        o3aVar.z0++;
    }

    public final void a() {
        boolean z = this.b;
        o3a o3aVar = this.f;
        if (z) {
            if (o3aVar.y0 == this) {
                o3aVar.y0 = null;
            }
        } else if (o3aVar.x0 == this) {
            o3aVar.x0 = null;
        }
    }

    public final boolean b() {
        if (this.f.w0) {
            return false;
        }
        boolean z = this.b;
        o3a o3aVar = this.f;
        return (z ? o3aVar.y0 : o3aVar.x0) == this;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        o3a o3aVar = this.f;
        int i = o3aVar.z0 - 1;
        o3aVar.z0 = i;
        HandlerThread handlerThread = o3aVar.A0;
        if (i > 0 || handlerThread == null) {
            return;
        }
        o3aVar.A0 = null;
        o3aVar.j.b("camera open results settled after release; quitting thread");
        handlerThread.quitSafely();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        if (!this.e || this.f.w0) {
            return;
        }
        this.a.onClosed(cameraDevice);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean b = b();
        c();
        if (this.f.w0 || !(this.d || b)) {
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
        if (!this.f.w0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onError(cameraDevice, i);
            return;
        }
        this.f.j.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + o3a.e(i) + ", warm=" + this.b);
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
            this.f.u0.add(cameraDevice);
            this.a.onOpened(cameraDevice);
            return;
        }
        this.f.j.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.w0);
        cameraDevice.close();
    }
}
