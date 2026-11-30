// default package

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class fr9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ gr9 f;

    public fr9(gr9 gr9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = gr9Var;
        this.a = stateCallback;
        this.b = z;
        gr9Var.w0++;
    }

    public final void a() {
        boolean z = this.b;
        gr9 gr9Var = this.f;
        if (z) {
            if (gr9Var.v0 == this) {
                gr9Var.v0 = null;
            }
        } else if (gr9Var.u0 == this) {
            gr9Var.u0 = null;
        }
    }

    public final boolean b() {
        if (this.f.t0) {
            return false;
        }
        boolean z = this.b;
        gr9 gr9Var = this.f;
        return (z ? gr9Var.v0 : gr9Var.u0) == this;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        gr9 gr9Var = this.f;
        int i = gr9Var.w0 - 1;
        gr9Var.w0 = i;
        HandlerThread handlerThread = gr9Var.x0;
        if (i > 0 || handlerThread == null) {
            return;
        }
        gr9Var.x0 = null;
        gr9Var.j.b("camera open results settled after release; quitting thread");
        handlerThread.quitSafely();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        if (!this.e || this.f.t0) {
            return;
        }
        this.a.onClosed(cameraDevice);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean b = b();
        c();
        if (this.f.t0 || !(this.d || b)) {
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
        if (!this.f.t0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onError(cameraDevice, i);
            return;
        }
        this.f.j.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + gr9.e(i) + ", warm=" + this.b);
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
            this.f.r0.add(cameraDevice);
            this.a.onOpened(cameraDevice);
            return;
        }
        this.f.j.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.t0);
        cameraDevice.close();
    }
}
