// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class ds9 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ks9 b;

    public /* synthetic */ ds9(ks9 ks9Var, byte b) {
        this.a = b;
        this.b = ks9Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        ks9 ks9Var = this.b;
        switch (b) {
            case 0:
                ks9Var.F(cameraDevice);
                break;
            default:
                ks9Var.F(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.s0.contains(cameraDevice));
                if (!this.b.s0.contains(cameraDevice)) {
                    ks9 ks9Var = this.b;
                    if (cameraDevice != ks9Var.o0) {
                        boolean z = (!ks9Var.U || this.b.Y || this.b.V) ? false : true;
                        ks9 ks9Var2 = this.b;
                        if (ks9Var2.y == cameraDevice) {
                            ks9Var2.k();
                            ks9Var2 = this.b;
                            ks9Var2.y = null;
                        }
                        ks9Var2.l(cameraDevice, 1);
                        if (z) {
                            this.b.L(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        ks9Var.B(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                ks9 ks9Var3 = this.b;
                os9 os9Var = ks9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = ks9Var3.s0;
                sb.append(arrayList.contains(cameraDevice));
                os9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    ks9Var3.B(cameraDevice, "disconnected", null);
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
        ks9 ks9Var = this.b;
        switch (b) {
            case 0:
                os9 os9Var = ks9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(ks9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = ks9Var.s0;
                sb.append(arrayList.contains(cameraDevice));
                os9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != ks9Var.o0) {
                        if (ks9Var.y == cameraDevice) {
                            ks9Var.k();
                            ks9Var.y = null;
                        }
                        ks9Var.l(cameraDevice, 1);
                        ks9Var.L(new IllegalStateException("Camera device error: " + ks9.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        ks9Var.B(cameraDevice, "error=" + ks9.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                os9 os9Var2 = ks9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(ks9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = ks9Var.s0;
                sb2.append(arrayList2.contains(cameraDevice));
                os9Var2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    ks9Var.B(cameraDevice, "error=" + ks9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + ks9.e(i) + " (" + i + ")"));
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
                os9 os9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(ks9.x(this.b.D0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + ks9.x(this.b.F0);
                } else {
                    str = "";
                }
                sb.append(str);
                os9Var.b(sb.toString());
                if (this.b.U) {
                    ks9 ks9Var = this.b;
                    if (!ks9Var.V) {
                        ks9Var.y = cameraDevice;
                        if (!ks9Var.k0) {
                            ks9Var.q();
                            break;
                        } else if (ks9Var.v0 == null && ks9Var.o0 != null) {
                            ks9Var.r();
                            break;
                        } else {
                            ks9Var.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                ks9 ks9Var2 = this.b;
                ks9Var2.l(cameraDevice, ks9Var2.V ? 2 : 1);
                break;
            default:
                if (this.b.U && !this.b.Y) {
                    ks9 ks9Var3 = this.b;
                    if (ks9Var3.k0 && ks9Var3.p0 != null && cameraDevice.getId().equals(this.b.p0.a)) {
                        ks9 ks9Var4 = this.b;
                        ks9Var4.o0 = cameraDevice;
                        ks9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.p0.b + ", elapsedMs=" + ks9.x(this.b.y0));
                        ks9 ks9Var5 = this.b;
                        if (ks9Var5.y != null && ks9Var5.z == null && !ks9Var5.V) {
                            ks9Var5.j.b("both camera devices opened; configuring dual sessions");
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
