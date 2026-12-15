// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class hw9 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw9 b;

    public /* synthetic */ hw9(nw9 nw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        nw9 nw9Var = this.b;
        switch (b) {
            case 0:
                nw9Var.G(cameraDevice);
                break;
            default:
                nw9Var.G(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.u0.contains(cameraDevice));
                if (!this.b.u0.contains(cameraDevice)) {
                    nw9 nw9Var = this.b;
                    if (cameraDevice != nw9Var.q0) {
                        boolean z = (!nw9Var.U || this.b.Y || this.b.V) ? false : true;
                        nw9 nw9Var2 = this.b;
                        if (nw9Var2.y == cameraDevice) {
                            nw9Var2.l();
                            nw9Var2 = this.b;
                            nw9Var2.y = null;
                        }
                        nw9Var2.m(cameraDevice, 1);
                        if (z) {
                            this.b.M(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        nw9Var.C(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                nw9 nw9Var3 = this.b;
                rw9 rw9Var = nw9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = nw9Var3.u0;
                sb.append(arrayList.contains(cameraDevice));
                rw9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    nw9Var3.C(cameraDevice, "disconnected", null);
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
        nw9 nw9Var = this.b;
        switch (b) {
            case 0:
                rw9 rw9Var = nw9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(nw9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = nw9Var.u0;
                sb.append(arrayList.contains(cameraDevice));
                rw9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != nw9Var.q0) {
                        if (nw9Var.y == cameraDevice) {
                            nw9Var.l();
                            nw9Var.y = null;
                        }
                        nw9Var.m(cameraDevice, 1);
                        nw9Var.M(new IllegalStateException("Camera device error: " + nw9.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        nw9Var.C(cameraDevice, "error=" + nw9.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                rw9 rw9Var2 = nw9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(nw9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = nw9Var.u0;
                sb2.append(arrayList2.contains(cameraDevice));
                rw9Var2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    nw9Var.C(cameraDevice, "error=" + nw9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + nw9.e(i) + " (" + i + ")"));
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
                rw9 rw9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(nw9.y(this.b.F0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + nw9.y(this.b.H0);
                } else {
                    str = "";
                }
                sb.append(str);
                rw9Var.b(sb.toString());
                if (this.b.U) {
                    nw9 nw9Var = this.b;
                    if (!nw9Var.V) {
                        nw9Var.y = cameraDevice;
                        if (!nw9Var.m0) {
                            nw9Var.r();
                            break;
                        } else if (nw9Var.x0 == null && nw9Var.q0 != null) {
                            nw9Var.s();
                            break;
                        } else {
                            nw9Var.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                nw9 nw9Var2 = this.b;
                nw9Var2.m(cameraDevice, nw9Var2.V ? 2 : 1);
                break;
            default:
                if (this.b.U && !this.b.Y) {
                    nw9 nw9Var3 = this.b;
                    if (nw9Var3.m0 && nw9Var3.r0 != null && cameraDevice.getId().equals(this.b.r0.a)) {
                        nw9 nw9Var4 = this.b;
                        nw9Var4.q0 = cameraDevice;
                        nw9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.r0.b + ", elapsedMs=" + nw9.y(this.b.A0));
                        nw9 nw9Var5 = this.b;
                        if (nw9Var5.y != null && nw9Var5.z == null && !nw9Var5.V) {
                            nw9Var5.j.b("both camera devices opened; configuring dual sessions");
                            this.b.s();
                            break;
                        }
                    }
                }
                this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                this.b.m(cameraDevice, 1);
                break;
        }
    }
}
