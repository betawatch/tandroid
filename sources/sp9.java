// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class sp9 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp9 b;

    public /* synthetic */ sp9(yp9 yp9Var, byte b) {
        this.a = b;
        this.b = yp9Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        yp9 yp9Var = this.b;
        switch (b) {
            case 0:
                yp9Var.F(cameraDevice);
                break;
            default:
                yp9Var.F(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.s0.contains(cameraDevice));
                if (!this.b.s0.contains(cameraDevice)) {
                    yp9 yp9Var = this.b;
                    if (cameraDevice != yp9Var.o0) {
                        boolean z = (!yp9Var.U || this.b.Y || this.b.V) ? false : true;
                        yp9 yp9Var2 = this.b;
                        if (yp9Var2.y == cameraDevice) {
                            yp9Var2.k();
                            yp9Var2 = this.b;
                            yp9Var2.y = null;
                        }
                        yp9Var2.l(cameraDevice, 1);
                        if (z) {
                            this.b.L(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        yp9Var.B(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                yp9 yp9Var3 = this.b;
                cq9 cq9Var = yp9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = yp9Var3.s0;
                sb.append(arrayList.contains(cameraDevice));
                cq9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    yp9Var3.B(cameraDevice, "disconnected", null);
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
        yp9 yp9Var = this.b;
        switch (b) {
            case 0:
                cq9 cq9Var = yp9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(yp9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = yp9Var.s0;
                sb.append(arrayList.contains(cameraDevice));
                cq9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != yp9Var.o0) {
                        if (yp9Var.y == cameraDevice) {
                            yp9Var.k();
                            yp9Var.y = null;
                        }
                        yp9Var.l(cameraDevice, 1);
                        yp9Var.L(new IllegalStateException("Camera device error: " + yp9.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        yp9Var.B(cameraDevice, "error=" + yp9.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                cq9 cq9Var2 = yp9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(yp9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = yp9Var.s0;
                sb2.append(arrayList2.contains(cameraDevice));
                cq9Var2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    yp9Var.B(cameraDevice, "error=" + yp9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + yp9.e(i) + " (" + i + ")"));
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
                cq9 cq9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(yp9.x(this.b.D0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + yp9.x(this.b.F0);
                } else {
                    str = "";
                }
                sb.append(str);
                cq9Var.b(sb.toString());
                if (this.b.U) {
                    yp9 yp9Var = this.b;
                    if (!yp9Var.V) {
                        yp9Var.y = cameraDevice;
                        if (!yp9Var.k0) {
                            yp9Var.q();
                            break;
                        } else if (yp9Var.v0 == null && yp9Var.o0 != null) {
                            yp9Var.r();
                            break;
                        } else {
                            yp9Var.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                yp9 yp9Var2 = this.b;
                yp9Var2.l(cameraDevice, yp9Var2.V ? 2 : 1);
                break;
            default:
                if (this.b.U && !this.b.Y) {
                    yp9 yp9Var3 = this.b;
                    if (yp9Var3.k0 && yp9Var3.p0 != null && cameraDevice.getId().equals(this.b.p0.a)) {
                        yp9 yp9Var4 = this.b;
                        yp9Var4.o0 = cameraDevice;
                        yp9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.p0.b + ", elapsedMs=" + yp9.x(this.b.y0));
                        yp9 yp9Var5 = this.b;
                        if (yp9Var5.y != null && yp9Var5.z == null && !yp9Var5.V) {
                            yp9Var5.j.b("both camera devices opened; configuring dual sessions");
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
