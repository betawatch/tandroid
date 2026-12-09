// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class fv9 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mv9 b;

    public /* synthetic */ fv9(mv9 mv9Var, byte b) {
        this.a = b;
        this.b = mv9Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        mv9 mv9Var = this.b;
        switch (b) {
            case 0:
                mv9Var.G(cameraDevice);
                break;
            default:
                mv9Var.G(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.u0.contains(cameraDevice));
                if (!this.b.u0.contains(cameraDevice)) {
                    mv9 mv9Var = this.b;
                    if (cameraDevice != mv9Var.q0) {
                        boolean z = (!mv9Var.U || this.b.Y || this.b.V) ? false : true;
                        mv9 mv9Var2 = this.b;
                        if (mv9Var2.y == cameraDevice) {
                            mv9Var2.l();
                            mv9Var2 = this.b;
                            mv9Var2.y = null;
                        }
                        mv9Var2.m(cameraDevice, 1);
                        if (z) {
                            this.b.M(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        mv9Var.C(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                mv9 mv9Var3 = this.b;
                qv9 qv9Var = mv9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = mv9Var3.u0;
                sb.append(arrayList.contains(cameraDevice));
                qv9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    mv9Var3.C(cameraDevice, "disconnected", null);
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
        mv9 mv9Var = this.b;
        switch (b) {
            case 0:
                qv9 qv9Var = mv9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(mv9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = mv9Var.u0;
                sb.append(arrayList.contains(cameraDevice));
                qv9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != mv9Var.q0) {
                        if (mv9Var.y == cameraDevice) {
                            mv9Var.l();
                            mv9Var.y = null;
                        }
                        mv9Var.m(cameraDevice, 1);
                        mv9Var.M(new IllegalStateException("Camera device error: " + mv9.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        mv9Var.C(cameraDevice, "error=" + mv9.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                qv9 qv9Var2 = mv9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(mv9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = mv9Var.u0;
                sb2.append(arrayList2.contains(cameraDevice));
                qv9Var2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    mv9Var.C(cameraDevice, "error=" + mv9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + mv9.e(i) + " (" + i + ")"));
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
                qv9 qv9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(mv9.y(this.b.F0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + mv9.y(this.b.H0);
                } else {
                    str = "";
                }
                sb.append(str);
                qv9Var.b(sb.toString());
                if (this.b.U) {
                    mv9 mv9Var = this.b;
                    if (!mv9Var.V) {
                        mv9Var.y = cameraDevice;
                        if (!mv9Var.m0) {
                            mv9Var.r();
                            break;
                        } else if (mv9Var.x0 == null && mv9Var.q0 != null) {
                            mv9Var.s();
                            break;
                        } else {
                            mv9Var.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                mv9 mv9Var2 = this.b;
                mv9Var2.m(cameraDevice, mv9Var2.V ? 2 : 1);
                break;
            default:
                if (this.b.U && !this.b.Y) {
                    mv9 mv9Var3 = this.b;
                    if (mv9Var3.m0 && mv9Var3.r0 != null && cameraDevice.getId().equals(this.b.r0.a)) {
                        mv9 mv9Var4 = this.b;
                        mv9Var4.q0 = cameraDevice;
                        mv9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.r0.b + ", elapsedMs=" + mv9.y(this.b.A0));
                        mv9 mv9Var5 = this.b;
                        if (mv9Var5.y != null && mv9Var5.z == null && !mv9Var5.V) {
                            mv9Var5.j.b("both camera devices opened; configuring dual sessions");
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
