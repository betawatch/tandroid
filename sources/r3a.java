// default package

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class r3a extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3a b;

    public /* synthetic */ r3a(x3a x3aVar, byte b) {
        this.a = b;
        this.b = x3aVar;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        byte b = this.a;
        x3a x3aVar = this.b;
        switch (b) {
            case 0:
                x3aVar.J(cameraDevice);
                break;
            default:
                x3aVar.J(cameraDevice);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                this.b.j.b("camera disconnected: id=" + cameraDevice.getId() + ", closing=" + this.b.w0.contains(cameraDevice));
                if (!this.b.w0.contains(cameraDevice)) {
                    x3a x3aVar = this.b;
                    if (cameraDevice != x3aVar.s0) {
                        boolean z = (!x3aVar.V || this.b.Z || this.b.W) ? false : true;
                        x3a x3aVar2 = this.b;
                        if (x3aVar2.y == cameraDevice) {
                            x3aVar2.k();
                            x3aVar2 = this.b;
                            x3aVar2.y = null;
                        }
                        x3aVar2.l(cameraDevice, 1);
                        if (z) {
                            this.b.Q(new IllegalStateException("Camera device disconnected"));
                            break;
                        }
                    } else {
                        x3aVar.C(cameraDevice, "disconnected", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
                break;
            default:
                x3a x3aVar3 = this.b;
                a4a a4aVar = x3aVar3.j;
                StringBuilder sb = new StringBuilder("warm camera disconnected: id=");
                sb.append(cameraDevice.getId());
                sb.append(", closing=");
                ArrayList arrayList = x3aVar3.w0;
                sb.append(arrayList.contains(cameraDevice));
                a4aVar.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    x3aVar3.C(cameraDevice, "disconnected", null);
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
        x3a x3aVar = this.b;
        switch (b) {
            case 0:
                a4a a4aVar = x3aVar.j;
                StringBuilder sb = new StringBuilder("camera error: id=");
                sb.append(cameraDevice.getId());
                sb.append(", error=");
                sb.append(x3a.e(i));
                sb.append(" (");
                sb.append(i);
                sb.append("), closing=");
                ArrayList arrayList = x3aVar.w0;
                sb.append(arrayList.contains(cameraDevice));
                a4aVar.b(sb.toString());
                if (!arrayList.contains(cameraDevice)) {
                    if (cameraDevice != x3aVar.s0) {
                        if (x3aVar.y == cameraDevice) {
                            x3aVar.k();
                            x3aVar.y = null;
                        }
                        x3aVar.l(cameraDevice, 1);
                        x3aVar.Q(new IllegalStateException("Camera device error: " + x3a.e(i) + " (" + i + ")"));
                        break;
                    } else {
                        x3aVar.C(cameraDevice, "error=" + x3a.e(i) + " (" + i + ")", null);
                        break;
                    }
                } else {
                    cameraDevice.close();
                    break;
                }
            default:
                a4a a4aVar2 = x3aVar.j;
                StringBuilder sb2 = new StringBuilder("warm camera error: id=");
                sb2.append(cameraDevice.getId());
                sb2.append(", error=");
                sb2.append(x3a.e(i));
                sb2.append(" (");
                sb2.append(i);
                sb2.append("), closing=");
                ArrayList arrayList2 = x3aVar.w0;
                sb2.append(arrayList2.contains(cameraDevice));
                a4aVar2.b(sb2.toString());
                if (!arrayList2.contains(cameraDevice)) {
                    x3aVar.C(cameraDevice, "error=" + x3a.e(i) + " (" + i + ")", new IllegalStateException("Warm camera device error: " + x3a.e(i) + " (" + i + ")"));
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
                a4a a4aVar = this.b.j;
                StringBuilder sb = new StringBuilder("camera opened: id=");
                sb.append(cameraDevice.getId());
                sb.append(", elapsedMs=");
                sb.append(x3a.y(this.b.H0));
                if (this.b.X) {
                    str = ", switchElapsedMs=" + x3a.y(this.b.J0);
                } else {
                    str = "";
                }
                sb.append(str);
                a4aVar.b(sb.toString());
                if (this.b.V) {
                    x3a x3aVar = this.b;
                    if (!x3aVar.W) {
                        x3aVar.y = cameraDevice;
                        boolean z = x3aVar.n0;
                        x3a x3aVar2 = this.b;
                        if (!z) {
                            x3aVar2.r();
                            break;
                        } else if (x3aVar2.z0 == null && x3aVar2.s0 != null) {
                            x3aVar2.s();
                            break;
                        } else {
                            x3aVar2.j.b("active camera opened; waiting for dual peer before sessions");
                            break;
                        }
                    }
                }
                x3a x3aVar3 = this.b;
                x3aVar3.l(cameraDevice, x3aVar3.W ? 2 : 1);
                break;
            default:
                if (!this.b.V || this.b.Z || !this.b.n0 || this.b.t0 == null || !cameraDevice.getId().equals(this.b.t0.a)) {
                    this.b.j.b("stale warm camera open ignored: id=" + cameraDevice.getId());
                    this.b.l(cameraDevice, 1);
                    break;
                } else {
                    x3a x3aVar4 = this.b;
                    x3aVar4.s0 = cameraDevice;
                    x3aVar4.j.b("warm camera opened: id=" + cameraDevice.getId() + ", facing=" + this.b.t0.b + ", elapsedMs=" + x3a.y(this.b.C0));
                    x3a x3aVar5 = this.b;
                    if (x3aVar5.y != null && x3aVar5.z == null && !x3aVar5.W) {
                        x3aVar5.j.b("both camera devices opened; configuring dual sessions");
                        this.b.s();
                        break;
                    }
                }
                break;
        }
    }
}
