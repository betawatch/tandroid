// default package

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class pu9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ qu9 f;

    public pu9(qu9 qu9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = qu9Var;
        this.a = stateCallback;
        this.b = z;
        qu9Var.y0++;
    }

    public final void a() {
        boolean z = this.b;
        qu9 qu9Var = this.f;
        if (z) {
            if (qu9Var.x0 == this) {
                qu9Var.x0 = null;
            }
        } else if (qu9Var.w0 == this) {
            qu9Var.w0 = null;
        }
    }

    public final boolean b() {
        if (this.f.v0) {
            return false;
        }
        boolean z = this.b;
        qu9 qu9Var = this.f;
        return (z ? qu9Var.x0 : qu9Var.w0) == this;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        qu9 qu9Var = this.f;
        int i = qu9Var.y0 - 1;
        qu9Var.y0 = i;
        HandlerThread handlerThread = qu9Var.z0;
        if (i > 0 || handlerThread == null) {
            return;
        }
        qu9Var.z0 = null;
        qu9Var.j.b("camera open results settled after release; quitting thread");
        handlerThread.quitSafely();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        if (!this.e || this.f.v0) {
            return;
        }
        this.a.onClosed(cameraDevice);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        boolean b = b();
        c();
        if (this.f.v0 || !(this.d || b)) {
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
        if (!this.f.v0 && (this.d || b)) {
            a();
            this.e = true;
            this.a.onError(cameraDevice, i);
            return;
        }
        this.f.j.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + qu9.e(i) + ", warm=" + this.b);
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
            this.f.t0.add(cameraDevice);
            this.a.onOpened(cameraDevice);
            return;
        }
        this.f.j.b("stale camera open closed: id=" + cameraDevice.getId() + ", warm=" + this.b + ", released=" + this.f.v0);
        cameraDevice.close();
    }
}
