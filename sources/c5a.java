// default package

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class c5a extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ d5a f;

    public c5a(d5a d5aVar, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = d5aVar;
        this.a = stateCallback;
        this.b = z;
        d5aVar.z0++;
    }

    public final void a() {
        boolean z = this.b;
        d5a d5aVar = this.f;
        if (z) {
            if (d5aVar.y0 == this) {
                d5aVar.y0 = null;
            }
        } else if (d5aVar.x0 == this) {
            d5aVar.x0 = null;
        }
    }

    public final boolean b() {
        if (this.f.w0) {
            return false;
        }
        boolean z = this.b;
        d5a d5aVar = this.f;
        return (z ? d5aVar.y0 : d5aVar.x0) == this;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        d5a d5aVar = this.f;
        int i = d5aVar.z0 - 1;
        d5aVar.z0 = i;
        HandlerThread handlerThread = d5aVar.A0;
        if (i > 0 || handlerThread == null) {
            return;
        }
        d5aVar.A0 = null;
        d5aVar.j.b("camera open results settled after release; quitting thread");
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
        this.f.j.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + d5a.e(i) + ", warm=" + this.b);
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
