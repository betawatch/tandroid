// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class dr9 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr9 b;

    public /* synthetic */ dr9(jr9 jr9Var, byte b) {
        this.a = b;
        this.b = jr9Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                jr9Var.J(cameraDevice);
                break;
            default:
                jr9Var.J(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.w0.contains(cameraDevice));
                if (!this.b.w0.contains(cameraDevice)) {
                    jr9 jr9Var = this.b;
                    if (cameraDevice != jr9Var.s0) {
                        boolean z = (!jr9Var.V || this.b.Z || this.b.W) ? false : true;
                        jr9 jr9Var2 = this.b;
                        if (jr9Var2.y == cameraDevice) {
                            jr9Var2.k();
                            jr9Var2 = this.b;
                            jr9Var2.y = null;
                        }
                        jr9Var2.l(cameraDevice, 1);
                        if (z) {
                            this.b.Q(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        jr9Var.C(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                jr9 jr9Var3 = this.b;
                mr9 mr9Var = jr9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = jr9Var3.w0;
                sb.append(arrayList.contains(cameraDevice));
                mr9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    jr9Var3.C(cameraDevice, "disconnected", null);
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
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                mr9 mr9Var = jr9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(jr9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = jr9Var.w0;
                sb.append(arrayList.contains(cameraDevice));
                mr9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != jr9Var.s0) {
                        if (jr9Var.y == cameraDevice) {
                            jr9Var.k();
                            jr9Var.y = null;
                        }
                        jr9Var.l(cameraDevice, 1);
                        jr9Var.Q(new IllegalStateException("Camera device error: " + jr9.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        jr9Var.C(cameraDevice, "error=" + jr9.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                mr9 mr9Var2 = jr9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(jr9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = jr9Var.w0;
                sb2.append(arrayList2.contains(cameraDevice));
                mr9Var2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    jr9Var.C(cameraDevice, "error=" + jr9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + jr9.e(i) + " (" + i + ")"));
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
                mr9 mr9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(jr9.y(this.b.H0));
                if (this.b.X) {
                    str = ", switchElapsedMs=" + jr9.y(this.b.J0);
                } else {
                    str = "";
                }
                sb.append(str);
                mr9Var.b(sb.toString());
                if (this.b.V) {
                    jr9 jr9Var = this.b;
                    if (!jr9Var.W) {
                        jr9Var.y = cameraDevice;
                        boolean z = jr9Var.n0;
                        jr9 jr9Var2 = this.b;
                        if (!z) {
                            jr9Var2.r();
                            break;
                        } else if (jr9Var2.z0 == null && jr9Var2.s0 != null) {
                            jr9Var2.s();
                            break;
                        } else {
                            jr9Var2.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                jr9 jr9Var3 = this.b;
                jr9Var3.l(cameraDevice, jr9Var3.W ? 2 : 1);
                break;
            default:
                if (!this.b.V || this.b.Z || !this.b.n0 || this.b.t0 == null || !cameraDevice.getId().equals(this.b.t0.a)) {
                    this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                    this.b.l(cameraDevice, 1);
                    break;
                } else {
                    jr9 jr9Var4 = this.b;
                    jr9Var4.s0 = cameraDevice;
                    jr9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.t0.b + ", elapsedMs=" + jr9.y(this.b.C0));
                    jr9 jr9Var5 = this.b;
                    if (jr9Var5.y != null && jr9Var5.z == null && !jr9Var5.W) {
                        jr9Var5.j.b("both camera devices opened; configuring dual sessions");
                        this.b.s();
                        break;
                    }
                }
                break;
        }
    }
}
