// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ju9 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu9 b;

    public /* synthetic */ ju9(qu9 qu9Var, byte b) {
        this.a = b;
        this.b = qu9Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        qu9 qu9Var = this.b;
        switch (b) {
            case 0:
                qu9Var.G(cameraDevice);
                break;
            default:
                qu9Var.G(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.u0.contains(cameraDevice));
                if (!this.b.u0.contains(cameraDevice)) {
                    qu9 qu9Var = this.b;
                    if (cameraDevice != qu9Var.q0) {
                        boolean z = (!qu9Var.U || this.b.Y || this.b.V) ? false : true;
                        qu9 qu9Var2 = this.b;
                        if (qu9Var2.y == cameraDevice) {
                            qu9Var2.l();
                            qu9Var2 = this.b;
                            qu9Var2.y = null;
                        }
                        qu9Var2.m(cameraDevice, 1);
                        if (z) {
                            this.b.M(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        qu9Var.C(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                qu9 qu9Var3 = this.b;
                uu9 uu9Var = qu9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = qu9Var3.u0;
                sb.append(arrayList.contains(cameraDevice));
                uu9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    qu9Var3.C(cameraDevice, "disconnected", null);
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
        qu9 qu9Var = this.b;
        switch (b) {
            case 0:
                uu9 uu9Var = qu9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(qu9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = qu9Var.u0;
                sb.append(arrayList.contains(cameraDevice));
                uu9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != qu9Var.q0) {
                        if (qu9Var.y == cameraDevice) {
                            qu9Var.l();
                            qu9Var.y = null;
                        }
                        qu9Var.m(cameraDevice, 1);
                        qu9Var.M(new IllegalStateException("Camera device error: " + qu9.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        qu9Var.C(cameraDevice, "error=" + qu9.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                uu9 uu9Var2 = qu9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(qu9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = qu9Var.u0;
                sb2.append(arrayList2.contains(cameraDevice));
                uu9Var2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    qu9Var.C(cameraDevice, "error=" + qu9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + qu9.e(i) + " (" + i + ")"));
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
                uu9 uu9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(qu9.y(this.b.F0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + qu9.y(this.b.H0);
                } else {
                    str = "";
                }
                sb.append(str);
                uu9Var.b(sb.toString());
                if (this.b.U) {
                    qu9 qu9Var = this.b;
                    if (!qu9Var.V) {
                        qu9Var.y = cameraDevice;
                        if (!qu9Var.m0) {
                            qu9Var.r();
                            break;
                        } else if (qu9Var.x0 == null && qu9Var.q0 != null) {
                            qu9Var.s();
                            break;
                        } else {
                            qu9Var.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                qu9 qu9Var2 = this.b;
                qu9Var2.m(cameraDevice, qu9Var2.V ? 2 : 1);
                break;
            default:
                if (this.b.U && !this.b.Y) {
                    qu9 qu9Var3 = this.b;
                    if (qu9Var3.m0 && qu9Var3.r0 != null && cameraDevice.getId().equals(this.b.r0.a)) {
                        qu9 qu9Var4 = this.b;
                        qu9Var4.q0 = cameraDevice;
                        qu9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.r0.b + ", elapsedMs=" + qu9.y(this.b.A0));
                        qu9 qu9Var5 = this.b;
                        if (qu9Var5.y != null && qu9Var5.z == null && !qu9Var5.V) {
                            qu9Var5.j.b("both camera devices opened; configuring dual sessions");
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
