// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class dw9 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw9 b;

    public /* synthetic */ dw9(jw9 jw9Var, byte b) {
        this.a = b;
        this.b = jw9Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        jw9 jw9Var = this.b;
        switch (b) {
            case 0:
                jw9Var.G(cameraDevice);
                break;
            default:
                jw9Var.G(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.u0.contains(cameraDevice));
                if (!this.b.u0.contains(cameraDevice)) {
                    jw9 jw9Var = this.b;
                    if (cameraDevice != jw9Var.q0) {
                        boolean z = (!jw9Var.U || this.b.Y || this.b.V) ? false : true;
                        jw9 jw9Var2 = this.b;
                        if (jw9Var2.y == cameraDevice) {
                            jw9Var2.l();
                            jw9Var2 = this.b;
                            jw9Var2.y = null;
                        }
                        jw9Var2.m(cameraDevice, 1);
                        if (z) {
                            this.b.M(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        jw9Var.C(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                jw9 jw9Var3 = this.b;
                nw9 nw9Var = jw9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = jw9Var3.u0;
                sb.append(arrayList.contains(cameraDevice));
                nw9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    jw9Var3.C(cameraDevice, "disconnected", null);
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
        jw9 jw9Var = this.b;
        switch (b) {
            case 0:
                nw9 nw9Var = jw9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(jw9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = jw9Var.u0;
                sb.append(arrayList.contains(cameraDevice));
                nw9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != jw9Var.q0) {
                        if (jw9Var.y == cameraDevice) {
                            jw9Var.l();
                            jw9Var.y = null;
                        }
                        jw9Var.m(cameraDevice, 1);
                        jw9Var.M(new IllegalStateException("Camera device error: " + jw9.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        jw9Var.C(cameraDevice, "error=" + jw9.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                nw9 nw9Var2 = jw9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(jw9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = jw9Var.u0;
                sb2.append(arrayList2.contains(cameraDevice));
                nw9Var2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    jw9Var.C(cameraDevice, "error=" + jw9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + jw9.e(i) + " (" + i + ")"));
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
                nw9 nw9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(jw9.y(this.b.F0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + jw9.y(this.b.H0);
                } else {
                    str = "";
                }
                sb.append(str);
                nw9Var.b(sb.toString());
                if (this.b.U) {
                    jw9 jw9Var = this.b;
                    if (!jw9Var.V) {
                        jw9Var.y = cameraDevice;
                        if (!jw9Var.m0) {
                            jw9Var.r();
                            break;
                        } else if (jw9Var.x0 == null && jw9Var.q0 != null) {
                            jw9Var.s();
                            break;
                        } else {
                            jw9Var.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                jw9 jw9Var2 = this.b;
                jw9Var2.m(cameraDevice, jw9Var2.V ? 2 : 1);
                break;
            default:
                if (this.b.U && !this.b.Y) {
                    jw9 jw9Var3 = this.b;
                    if (jw9Var3.m0 && jw9Var3.r0 != null && cameraDevice.getId().equals(this.b.r0.a)) {
                        jw9 jw9Var4 = this.b;
                        jw9Var4.q0 = cameraDevice;
                        jw9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.r0.b + ", elapsedMs=" + jw9.y(this.b.A0));
                        jw9 jw9Var5 = this.b;
                        if (jw9Var5.y != null && jw9Var5.z == null && !jw9Var5.V) {
                            jw9Var5.j.b("both camera devices opened; configuring dual sessions");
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
