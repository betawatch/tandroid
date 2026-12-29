// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class cx9 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix9 b;

    public /* synthetic */ cx9(ix9 ix9Var, byte b) {
        this.a = b;
        this.b = ix9Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        ix9 ix9Var = this.b;
        switch (b) {
            case 0:
                ix9Var.J(cameraDevice);
                break;
            default:
                ix9Var.J(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.w0.contains(cameraDevice));
                if (!this.b.w0.contains(cameraDevice)) {
                    ix9 ix9Var = this.b;
                    if (cameraDevice != ix9Var.s0) {
                        boolean z = (!ix9Var.V || this.b.Z || this.b.W) ? false : true;
                        ix9 ix9Var2 = this.b;
                        if (ix9Var2.y == cameraDevice) {
                            ix9Var2.k();
                            ix9Var2 = this.b;
                            ix9Var2.y = null;
                        }
                        ix9Var2.l(cameraDevice, 1);
                        if (z) {
                            this.b.Q(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        ix9Var.C(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                ix9 ix9Var3 = this.b;
                lx9 lx9Var = ix9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = ix9Var3.w0;
                sb.append(arrayList.contains(cameraDevice));
                lx9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    ix9Var3.C(cameraDevice, "disconnected", null);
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
        ix9 ix9Var = this.b;
        switch (b) {
            case 0:
                lx9 lx9Var = ix9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(ix9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = ix9Var.w0;
                sb.append(arrayList.contains(cameraDevice));
                lx9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != ix9Var.s0) {
                        if (ix9Var.y == cameraDevice) {
                            ix9Var.k();
                            ix9Var.y = null;
                        }
                        ix9Var.l(cameraDevice, 1);
                        ix9Var.Q(new IllegalStateException("Camera device error: " + ix9.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        ix9Var.C(cameraDevice, "error=" + ix9.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                lx9 lx9Var2 = ix9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(ix9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = ix9Var.w0;
                sb2.append(arrayList2.contains(cameraDevice));
                lx9Var2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    ix9Var.C(cameraDevice, "error=" + ix9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + ix9.e(i) + " (" + i + ")"));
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
                lx9 lx9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(ix9.y(this.b.H0));
                if (this.b.X) {
                    str = ", switchElapsedMs=" + ix9.y(this.b.J0);
                } else {
                    str = "";
                }
                sb.append(str);
                lx9Var.b(sb.toString());
                if (this.b.V) {
                    ix9 ix9Var = this.b;
                    if (!ix9Var.W) {
                        ix9Var.y = cameraDevice;
                        boolean z = ix9Var.n0;
                        ix9 ix9Var2 = this.b;
                        if (!z) {
                            ix9Var2.r();
                            break;
                        } else if (ix9Var2.z0 == null && ix9Var2.s0 != null) {
                            ix9Var2.s();
                            break;
                        } else {
                            ix9Var2.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                ix9 ix9Var3 = this.b;
                ix9Var3.l(cameraDevice, ix9Var3.W ? 2 : 1);
                break;
            default:
                if (!this.b.V || this.b.Z || !this.b.n0 || this.b.t0 == null || !cameraDevice.getId().equals(this.b.t0.a)) {
                    this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                    this.b.l(cameraDevice, 1);
                    break;
                } else {
                    ix9 ix9Var4 = this.b;
                    ix9Var4.s0 = cameraDevice;
                    ix9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.t0.b + ", elapsedMs=" + ix9.y(this.b.C0));
                    ix9 ix9Var5 = this.b;
                    if (ix9Var5.y != null && ix9Var5.z == null && !ix9Var5.W) {
                        ix9Var5.j.b("both camera devices opened; configuring dual sessions");
                        this.b.s();
                        break;
                    }
                }
                break;
        }
    }
}
