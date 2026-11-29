// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class bq9 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq9 b;

    public /* synthetic */ bq9(iq9 iq9Var, byte b) {
        this.a = b;
        this.b = iq9Var;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        iq9 iq9Var = this.b;
        switch (b) {
            case 0:
                iq9Var.F(cameraDevice);
                break;
            default:
                iq9Var.F(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.s0.contains(cameraDevice));
                if (!this.b.s0.contains(cameraDevice)) {
                    iq9 iq9Var = this.b;
                    if (cameraDevice != iq9Var.o0) {
                        boolean z = (!iq9Var.U || this.b.Y || this.b.V) ? false : true;
                        iq9 iq9Var2 = this.b;
                        if (iq9Var2.y == cameraDevice) {
                            iq9Var2.k();
                            iq9Var2 = this.b;
                            iq9Var2.y = null;
                        }
                        iq9Var2.l(cameraDevice, 1);
                        if (z) {
                            this.b.L(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        iq9Var.B(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                iq9 iq9Var3 = this.b;
                mq9 mq9Var = iq9Var3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = iq9Var3.s0;
                sb.append(arrayList.contains(cameraDevice));
                mq9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    iq9Var3.B(cameraDevice, "disconnected", null);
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
        iq9 iq9Var = this.b;
        switch (b) {
            case 0:
                mq9 mq9Var = iq9Var.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(iq9.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = iq9Var.s0;
                sb.append(arrayList.contains(cameraDevice));
                mq9Var.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != iq9Var.o0) {
                        if (iq9Var.y == cameraDevice) {
                            iq9Var.k();
                            iq9Var.y = null;
                        }
                        iq9Var.l(cameraDevice, 1);
                        iq9Var.L(new IllegalStateException("Camera device error: " + iq9.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        iq9Var.B(cameraDevice, "error=" + iq9.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                mq9 mq9Var2 = iq9Var.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(iq9.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = iq9Var.s0;
                sb2.append(arrayList2.contains(cameraDevice));
                mq9Var2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    iq9Var.B(cameraDevice, "error=" + iq9.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + iq9.e(i) + " (" + i + ")"));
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
                mq9 mq9Var = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(iq9.x(this.b.D0));
                if (this.b.W) {
                    str = ", switchElapsedMs=" + iq9.x(this.b.F0);
                } else {
                    str = "";
                }
                sb.append(str);
                mq9Var.b(sb.toString());
                if (this.b.U) {
                    iq9 iq9Var = this.b;
                    if (!iq9Var.V) {
                        iq9Var.y = cameraDevice;
                        if (!iq9Var.k0) {
                            iq9Var.q();
                            break;
                        } else if (iq9Var.v0 == null && iq9Var.o0 != null) {
                            iq9Var.r();
                            break;
                        } else {
                            iq9Var.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                iq9 iq9Var2 = this.b;
                iq9Var2.l(cameraDevice, iq9Var2.V ? 2 : 1);
                break;
            default:
                if (this.b.U && !this.b.Y) {
                    iq9 iq9Var3 = this.b;
                    if (iq9Var3.k0 && iq9Var3.p0 != null && cameraDevice.getId().equals(this.b.p0.a)) {
                        iq9 iq9Var4 = this.b;
                        iq9Var4.o0 = cameraDevice;
                        iq9Var4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.p0.b + ", elapsedMs=" + iq9.x(this.b.y0));
                        iq9 iq9Var5 = this.b;
                        if (iq9Var5.y != null && iq9Var5.z == null && !iq9Var5.V) {
                            iq9Var5.j.b("both camera devices opened; configuring dual sessions");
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
