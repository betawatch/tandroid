// default package

import android.hardware.camera2.CameraDevice;
import android.os.HandlerThread;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class bn9 extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ cn9 f;

    public bn9(cn9 cn9Var, CameraDevice.StateCallback stateCallback, boolean z) {
        this.f = cn9Var;
        this.a = stateCallback;
        this.b = z;
        cn9Var.A0++;
    }

    public final void a() {
        boolean z = this.b;
        cn9 cn9Var = this.f;
        if (z) {
            if (cn9Var.z0 == this) {
                cn9Var.z0 = null;
            }
        } else if (cn9Var.y0 == this) {
            cn9Var.y0 = null;
        }
    }

    public final boolean b() {
        if (this.f.x0) {
            return false;
        }
        boolean z = this.b;
        cn9 cn9Var = this.f;
        return (z ? cn9Var.z0 : cn9Var.y0) == this;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        cn9 cn9Var = this.f;
        int i = cn9Var.A0 - 1;
        cn9Var.A0 = i;
        HandlerThread handlerThread = cn9Var.B0;
        if (i > 0 || handlerThread == null) {
            return;
        }
        cn9Var.B0 = null;
        cn9Var.j.b("camera open results settled after release; quitting thread");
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
        this.f.j.b("stale camera error ignored: id=" + cameraDevice.getId() + ", error=" + cn9.e(i) + ", warm=" + this.b);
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
