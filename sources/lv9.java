// default package

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class lv9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ mv9 f;

    public lv9(mv9 mv9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = mv9Var;
        this.a = stateCallback;
        this.b = z;
        mv9Var.y0++;
    }

    public final void a() {
        boolean z = this.b;
        mv9 mv9Var = this.f;
        if (z) {
            if (mv9Var.x0 == this) {
                mv9Var.x0 = null;
            }
        } else if (mv9Var.w0 == this) {
            mv9Var.w0 = null;
        }
    }

    public final boolean b() {
        if (this.f.v0) {
            return false;
        }
        boolean z = this.b;
        mv9 mv9Var = this.f;
        return (z ? mv9Var.x0 : mv9Var.w0) == this;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        mv9 mv9Var = this.f;
        int i = mv9Var.y0 - 1;
        mv9Var.y0 = i;
        HandlerThread handlerThread = mv9Var.z0;
        if (i > 0 || handlerThread == null) {
            return;
        }
        mv9Var.z0 = null;
        mv9Var.j.b("camera open results settled after release; quitting thread");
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
        this.f.j.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + mv9.e(i) + ", warm=" + this.b);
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
