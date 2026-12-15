// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class jw9 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw9 b;

    public /* synthetic */ jw9(pw9 pw9Var, byte b) {
        this.a = b;
        this.b = pw9Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        pw9 pw9Var = this.b;
        switch (b) {
            case 0:
                pw9Var.G(cameraDevice);
                break;
            default:
                pw9Var.G(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.u0.contains(cameraDevice));
                if (!this.b.u0.contains(cameraDevice)) {
                    pw9 pw9Var = this.b;
                    if (cameraDevice != pw9Var.q0) {
                        boolean z = (!pw9Var.U || this.b.Y || this.b.V) ? false : true;
                        pw9 pw9Var2 = this.b;
                        if (pw9Var2.y == cameraDevice) {
                            pw9Var2.l();
                            pw9Var2 = this.b;
                            pw9Var2.y = null;
                        }
                        pw9Var2.m(cameraDevice, 1);
                        if (z) {
                            this.b.M(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        pw9Var.C(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                pw9 pw9Var3 = this.b;
                tw9 tw9Var = pw9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = pw9Var3.u0;
                sb.append(arrayList.contains(cameraDevice));
                tw9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    pw9Var3.C(cameraDevice, "disconnected", null);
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
        pw9 pw9Var = this.b;
        switch (b) {
            case 0:
                tw9 tw9Var = pw9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(pw9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = pw9Var.u0;
                sb.append(arrayList.contains(cameraDevice));
                tw9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != pw9Var.q0) {
                        if (pw9Var.y == cameraDevice) {
                            pw9Var.l();
                            pw9Var.y = null;
                        }
                        pw9Var.m(cameraDevice, 1);
                        pw9Var.M(new IllegalStateException("Camera device error: " + pw9.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        pw9Var.C(cameraDevice, "error=" + pw9.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                tw9 tw9Var2 = pw9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(pw9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = pw9Var.u0;
                sb2.append(arrayList2.contains(cameraDevice));
                tw9Var2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    pw9Var.C(cameraDevice, "error=" + pw9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + pw9.e(i) + " (" + i + ")"));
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
                tw9 tw9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(pw9.y(this.b.F0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + pw9.y(this.b.H0);
                } else {
                    str = "";
                }
                sb.append(str);
                tw9Var.b(sb.toString());
                if (this.b.U) {
                    pw9 pw9Var = this.b;
                    if (!pw9Var.V) {
                        pw9Var.y = cameraDevice;
                        if (!pw9Var.m0) {
                            pw9Var.r();
                            break;
                        } else if (pw9Var.x0 == null && pw9Var.q0 != null) {
                            pw9Var.s();
                            break;
                        } else {
                            pw9Var.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                pw9 pw9Var2 = this.b;
                pw9Var2.m(cameraDevice, pw9Var2.V ? 2 : 1);
                break;
            default:
                if (this.b.U && !this.b.Y) {
                    pw9 pw9Var3 = this.b;
                    if (pw9Var3.m0 && pw9Var3.r0 != null && cameraDevice.getId().equals(this.b.r0.a)) {
                        pw9 pw9Var4 = this.b;
                        pw9Var4.q0 = cameraDevice;
                        pw9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.r0.b + ", elapsedMs=" + pw9.y(this.b.A0));
                        pw9 pw9Var5 = this.b;
                        if (pw9Var5.y != null && pw9Var5.z == null && !pw9Var5.V) {
                            pw9Var5.j.b("both camera devices opened; configuring dual sessions");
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
