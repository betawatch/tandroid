// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class ts9 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at9 b;

    public /* synthetic */ ts9(at9 at9Var, byte b) {
        this.a = b;
        this.b = at9Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        at9 at9Var = this.b;
        switch (b) {
            case 0:
                at9Var.F(cameraDevice);
                break;
            default:
                at9Var.F(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.s0.contains(cameraDevice));
                if (!this.b.s0.contains(cameraDevice)) {
                    at9 at9Var = this.b;
                    if (cameraDevice != at9Var.o0) {
                        boolean z = (!at9Var.U || this.b.Y || this.b.V) ? false : true;
                        at9 at9Var2 = this.b;
                        if (at9Var2.y == cameraDevice) {
                            at9Var2.k();
                            at9Var2 = this.b;
                            at9Var2.y = null;
                        }
                        at9Var2.l(cameraDevice, 1);
                        if (z) {
                            this.b.L(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        at9Var.B(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                at9 at9Var3 = this.b;
                et9 et9Var = at9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = at9Var3.s0;
                sb.append(arrayList.contains(cameraDevice));
                et9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    at9Var3.B(cameraDevice, "disconnected", null);
                    break;
                } else {
                    cameraDevice.close();
                    break;
                }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        byte b = this.a;
        at9 at9Var = this.b;
        switch (b) {
            case 0:
                et9 et9Var = at9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(at9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = at9Var.s0;
                sb.append(arrayList.contains(cameraDevice));
                et9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != at9Var.o0) {
                        if (at9Var.y == cameraDevice) {
                            at9Var.k();
                            at9Var.y = null;
                        }
                        at9Var.l(cameraDevice, 1);
                        at9Var.L(new IllegalStateException("Camera device error: " + at9.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        at9Var.B(cameraDevice, "error=" + at9.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                et9 et9Var2 = at9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(at9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = at9Var.s0;
                sb2.append(arrayList2.contains(cameraDevice));
                et9Var2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    at9Var.B(cameraDevice, "error=" + at9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + at9.e(i) + " (" + i + ")"));
                    break;
                } else {
                    cameraDevice.close();
                    break;
                }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        String str;
        switch (this.a) {
            case 0:
                et9 et9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(at9.x(this.b.D0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + at9.x(this.b.F0);
                } else {
                    str = "";
                }
                sb.append(str);
                et9Var.b(sb.toString());
                if (this.b.U) {
                    at9 at9Var = this.b;
                    if (!at9Var.V) {
                        at9Var.y = cameraDevice;
                        if (!at9Var.k0) {
                            at9Var.q();
                            break;
                        } else if (at9Var.v0 == null && at9Var.o0 != null) {
                            at9Var.r();
                            break;
                        } else {
                            at9Var.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                at9 at9Var2 = this.b;
                at9Var2.l(cameraDevice, at9Var2.V ? 2 : 1);
                break;
            default:
                if (this.b.U && !this.b.Y) {
                    at9 at9Var3 = this.b;
                    if (at9Var3.k0 && at9Var3.p0 != null && cameraDevice.getId().equals(this.b.p0.a)) {
                        at9 at9Var4 = this.b;
                        at9Var4.o0 = cameraDevice;
                        at9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.p0.b + ", elapsedMs=" + at9.x(this.b.y0));
                        at9 at9Var5 = this.b;
                        if (at9Var5.y != null && at9Var5.z == null && !at9Var5.V) {
                            at9Var5.j.b("both camera devices opened; configuring dual sessions");
                            this.b.r();
                            break;
                        }
                    }
                }
                this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                this.b.l(cameraDevice, 1);
                break;
        }
    }
}
